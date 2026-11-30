package com.ejemplo.libros.dto;

import java.math.BigDecimal;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record LibroRequest(
    @NotBlank 
    @Size (max = 200)
    String titulo,

    @NotBlank
    @Size (max = 20)
    String isbn,

   @Min(1000) 
   @Max(2100) 
   Integer anioPublicacion,
   
   @Size(max = 120) 
   String editorial,
        
   @NotNull 
   @DecimalMin("0.0") 
   BigDecimal precio,
        
   @NotNull 
   @Min(0) 
   Integer stock,

   @NotNull 
   Long autorId,

   @NotNull 
   Long categoriaId
) {}