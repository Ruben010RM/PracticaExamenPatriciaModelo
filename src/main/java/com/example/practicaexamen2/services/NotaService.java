package com.example.practicaexamen2.services;
import java.util.List;
import com.example.practicaexamen2.domains.Nota;

public interface NotaService {
    List<Nota> obtenerTodos();
    Nota obtenerPorId(Long id);
    Nota anadir(Nota nota);
    Nota editar(Nota nota);
    void borrarPorId(Long id);
    Double obtenerNotaMediaPorAlumno(Long id);
}

