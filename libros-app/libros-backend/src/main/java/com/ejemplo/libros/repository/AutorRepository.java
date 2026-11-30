package com.ejemplo.libros.repository;

import com.ejemplo.libros.model.Autor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository 
public interface AutorRepository extends JpaRepository<Autor, Long> {
    
}
