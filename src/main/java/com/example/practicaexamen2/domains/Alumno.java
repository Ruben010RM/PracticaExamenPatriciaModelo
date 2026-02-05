package com.example.practicaexamen2.domains;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
@EqualsAndHashCode(of = "id")
public class Alumno {
    @Id
    @GeneratedValue
    private Long id;

    @NotBlank
    private String nombre;

    private int edad;

    private boolean esMayorEdad;
}
