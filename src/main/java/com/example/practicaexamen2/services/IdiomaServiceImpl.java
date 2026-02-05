package com.example.practicaexamen2.services;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.practicaexamen2.domains.Idioma;
import com.example.practicaexamen2.repositories.IdiomaRepository;

@Service
public class IdiomaServiceImpl implements IdiomaService {
    //Lo mismo que en AlumnoServceImpl pero mas simple(leer ese archivo)
    @Autowired
    IdiomaRepository repository;

        public List<Idioma> obtenerTodos() {
        return repository.findAll();
    }

    public Idioma obtenerPorId(Long id) {
       return repository.findById(id).orElseThrow(()-> new RuntimeException("Couldn't find the language"));
    }

    public Idioma anadir(Idioma idioma) {
        if(idioma == null) throw new RuntimeException("Couldn't add to the DDBB");
        repository.save(idioma);
        return idioma;
    }

    public Idioma editar(Idioma idioma) {
        Idioma alumnoEditar = obtenerPorId(idioma.getId());
        repository.save(idioma);
        return idioma;
    }       

    public void borrarPorId(Long id) {
        repository.delete(obtenerPorId(id));
    }
    
    
}
