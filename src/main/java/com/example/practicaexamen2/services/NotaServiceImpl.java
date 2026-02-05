package com.example.practicaexamen2.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.practicaexamen2.domains.Nota;
import com.example.practicaexamen2.exceptions.AlumnoNotFoundException;
import com.example.practicaexamen2.repositories.NotaRepository;

@Service
public class NotaServiceImpl implements NotaService{
    //Lo mismo que en AlumnoServceImpl pero mas simple(leer ese archivo)
    //Solo destaca el obtenerMedia
    @Autowired
    NotaRepository repository;

    public List<Nota> obtenerTodos() {
       return repository.findAll();
    }

    public Nota obtenerPorId(Long id) {
        return repository.findById(id).orElseThrow(()-> new RuntimeException("Couldn't find the mark"));
    }

    public Nota anadir(Nota nota) {
        if(nota == null) throw new RuntimeException("Couldn't add to the DDBB");
        repository.save(nota);
        return nota;
    }

    public Nota editar(Nota nota) {
        Nota alumnoEditar = obtenerPorId(nota.getId());
        repository.save(nota);
        return nota;
    }

    @Override
    public void borrarPorId(Long id) {
        repository.delete(obtenerPorId(id));;
    }

    //Devuelve la mediia de nota de un alumnno pasando su id, si no devuelve nada el optional es porque el alumo no existe
    //asi que usamos la excepcion personalizada
    @Override
    public Double obtenerNotaMediaPorAlumno(Long id) {
        return repository.obtenerPuntuacionMediaPorAlumno(id).orElseThrow(()-> new AlumnoNotFoundException()) ;
    }
    
}
