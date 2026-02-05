package com.example.practicaexamen2.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.practicaexamen2.domains.Alumno;

public interface AlumnoRepository extends JpaRepository<Alumno, Long> {
}
