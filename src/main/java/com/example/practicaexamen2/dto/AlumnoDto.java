package com.example.practicaexamen2.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class AlumnoDto {
    @NotBlank
    private String nombre;

    @NotNull
    @Min(value = 1)
    private int edad;
}
