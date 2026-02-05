package com.example.practicaexamen2.services;
import java.util.List;
import com.example.practicaexamen2.domains.Alumno;
import com.example.practicaexamen2.dto.AlumnoDto;

public interface AlumnoService {
    List<Alumno> obtenerTodos();
    Alumno obtenerPorId(Long id);
    Alumno anadir(Alumno alumno);
    Alumno anadir(AlumnoDto alumno);
    Alumno editar(Alumno alumno);
    void borrarPorId(Long id);
}
