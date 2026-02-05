package com.example.practicaexamen2.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.practicaexamen2.domains.Nota;

public interface NotaRepository extends JpaRepository<Nota, Long> {
    //Busca en la tabla de notas, la media de nota de un alumn en especfico, hecho con query parametrizada que previene SQL Injections
    @Query("SELECT AVG(n.puntuacion) FROM Nota n WHERE n.alumno.id = :alumnoId")
    Optional<Double> obtenerPuntuacionMediaPorAlumno(@Param("alumnoId") Long alumnoId);
}
