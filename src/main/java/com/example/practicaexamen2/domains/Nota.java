package com.example.practicaexamen2.domains;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(of = "id")
public class Nota {
    @Id
    @GeneratedValue
    private Long id;

    @ManyToOne
    private Alumno alumno;

    @ManyToOne
    private Idioma idioma;

    private Double puntuacion;
}
