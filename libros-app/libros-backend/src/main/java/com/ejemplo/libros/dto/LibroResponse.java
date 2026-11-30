package com.ejemplo.libros.dto;

import java.math.BigDecimal;

public record LibroResponse(
    Long id,
    String titulo,
    String isbn,
    Integer anioPublicacion,
    String editorial,
    BigDecimal precio,
    Integer stock,
    Long autorId,
    Long categoriaId,
    String autorNombre,
    String categoriaNombre
) {}


       
       

