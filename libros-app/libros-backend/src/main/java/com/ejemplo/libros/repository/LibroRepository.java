package com.ejemplo.libros.repository;

import org.springframework.stereotype.Repository;
import com.ejemplo.libros.model.Libro;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

@Repository 
public interface LibroRepository extends JpaRepository<Libro, Long> {


    // Spring genera el SQL a partir del nombre del método
    List<Libro> findByTituloContainingIgnoreCaseOrderByTituloAsc(String titulo);

    List<Libro> findByTituloContainingIgnoreCase(String titulo);

    List<Libro> findByAutorId(Long autorId);

    List<Libro> findByCategoriaId(Long categoriaId);

    
    
}
