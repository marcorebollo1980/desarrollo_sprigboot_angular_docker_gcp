package com.ejemplo.libros.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.ejemplo.libros.dto.LibroRequest;
import com.ejemplo.libros.dto.LibroResponse;
import com.ejemplo.libros.exception.RecursoNoEncontradoException;
import com.ejemplo.libros.model.Libro;
import com.ejemplo.libros.repository.AutorRepository;
import com.ejemplo.libros.repository.CategoriaRepository;
import com.ejemplo.libros.repository.LibroRepository;

import org.springframework.transaction.annotation.Transactional;

@Service 
public class LibroService {

    private final LibroRepository libroRepository;
    private final AutorRepository autorRepository;
    private final CategoriaRepository categoriaRepository;

    public LibroService(LibroRepository libroRepository, AutorRepository autorRepository, CategoriaRepository categoriaRepository) {
        this.libroRepository = libroRepository;
        this.autorRepository = autorRepository;
        this.categoriaRepository = categoriaRepository;
    }

    @Transactional(readOnly = true)
    public List<LibroResponse> listar(String q) {

        List<Libro> libros = (q == null || q.isEmpty()) 
        ? libroRepository.findAll() 
        : libroRepository.findByTituloContainingIgnoreCaseOrderByTituloAsc(q.trim());
        return libros.stream().map(this::aRespuesta).toList();
    }

    @Transactional(readOnly = true)
    public LibroResponse obtener(Long id){
        return aRespuesta(buscar(id));  
    }

    @Transactional 
    public LibroResponse crear(LibroRequest r){
        Libro libro = new Libro();
        aplicar(libro, r);
        libroRepository.saveAndFlush(libro);
        return aRespuesta(libro);
    }
    
    @Transactional
    public LibroResponse actualizar(Long id, LibroRequest r){
        Libro libro = buscar(id);
        aplicar(libro, r);
        libroRepository.saveAndFlush(libro);
        return aRespuesta(libro);
    }

    @Transactional
    public void eliminar(Long id){
       Libro libro = buscar(id);
       libroRepository.delete(libro);
    }

    // Implementacion metodos privados
    private Libro buscar(Long id){
        return libroRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Libro no encontrado: " + id));
    }



    private void aplicar(Libro libro, LibroRequest r){
        // Implementación del método aplicar
        libro.setTitulo(r.titulo());
        libro.setIsbn(r.isbn());
        libro.setAnioPublicacion(r.anioPublicacion());
        libro.setEditorial(r.editorial());
        libro.setPrecio(r.precio());
        libro.setStock(r.stock());
        libro.setAutor(autorRepository.findById(r.autorId())
                .orElseThrow(() -> new RecursoNoEncontradoException("Autor no encontrado: " + r.autorId())));
        libro.setCategoria(categoriaRepository.findById(r.categoriaId())
                .orElseThrow(() -> new RecursoNoEncontradoException("Categoría no encontrada: " + r.categoriaId())));
    }

    private LibroResponse aRespuesta(Libro libro) {
        return new LibroResponse(
            libro.getId(),
            libro.getTitulo(),
            libro.getIsbn(),
            libro.getAnioPublicacion(),
            libro.getEditorial(),
            libro.getPrecio(),
            libro.getStock(),
            libro.getAutor().getId(),
            libro.getCategoria().getId(),
            libro.getAutor().getNombre() + " " + libro.getAutor().getApellido(),
            libro.getCategoria().getNombre()
        );
    }

}
