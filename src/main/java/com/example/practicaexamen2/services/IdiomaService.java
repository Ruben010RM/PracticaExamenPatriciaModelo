package com.example.practicaexamen2.services;
import java.util.List;
import com.example.practicaexamen2.domains.Idioma;

public interface IdiomaService {
    List<Idioma> obtenerTodos();
    Idioma obtenerPorId(Long id);
    Idioma anadir(Idioma idioma);
    Idioma editar(Idioma idioma);
    void borrarPorId(Long id);
}
