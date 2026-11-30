package com.ejemplo.libros.repository;

import org.springframework.stereotype.Repository;
import com.ejemplo.libros.model.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * CategoriaRepository
 */
@Repository 
public interface CategoriaRepository extends JpaRepository<Categoria, Long> {
    
}
