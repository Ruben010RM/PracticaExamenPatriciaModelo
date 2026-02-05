package com.example.practicaexamen2.services;
import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.practicaexamen2.domains.Alumno;
import com.example.practicaexamen2.dto.AlumnoDto;
import com.example.practicaexamen2.exceptions.AlumnoNotFoundException;
import com.example.practicaexamen2.repositories.AlumnoRepository;

@Service
public class AlumnoServiceImpl implements AlumnoService{
    //Indicamos que este servicio usara la base de datos para consultas/modificaciones
    @Autowired
    AlumnoRepository repository;

    //Una vez instalada la dependencia del ModelMapper(Pom) y creado su fichero de Confguration, podemos usarla como
    //un servicio mas. Usandolo para convertir clases entre si siempre y cuando coincidan en atributos
    @Autowired
    ModelMapper mapper;

    //Devuelve toodos los alumnos de la BBDD
    public List<Alumno> obtenerTodos() {
        return repository.findAll();
    }

    //Al buscar por ID puede no devolver ningun objet asi que lanzamos excepcion personalizada si no encuetra
    //No hace falta el throws en el metodo porque la excepcionn hereda de RuntimeException no de Exception
    public Alumno obtenerPorId(Long id) {
       return repository.findById(id).orElseThrow(()-> new AlumnoNotFoundException());
    }

    //Almacenamos un alumno completo en la BBDD
    public Alumno anadir(Alumno alumno) {
        if(alumno == null) throw new RuntimeException("Couldn't add to the DDBB");
        return repository.save(alumno);
    }

    //Sobrecarga de metodos (mismo metodo pero diferentes parametros), primero convierte el dto a dominio y 
    // luego guarda el Alumnoo devuelto en la BBDD
    public Alumno anadir(AlumnoDto dto){
        Alumno alumno = dtoToAlumnoConverter(dto);
        return repository.save(alumno);
    }

    //Solo verificamos que el alumno exista en la BBDD (a traves de ID unico) y luego sobreescribimos
    public Alumno editar(Alumno alumno) {
        Alumno alumnoEditar = obtenerPorId(alumno.getId());
        return repository.save(alumno);
    }       

    //Eliminamos un Alumno de la BBDD usando el metodo declaradoo antes, saltando la excepcion si no lo encuentra
    public void borrarPorId(Long id) {
        repository.delete(obtenerPorId(id));
    }
    
    //Conversor que se encarga de crear la clase Alumno en base a un dto con menos campos y setear aquel que necesite
    //en base a una condicion
    public Alumno dtoToAlumnoConverter(AlumnoDto dto){
        Alumno alumno = mapper.map(dto, Alumno.class);
        if(dto.getEdad() >= 18)alumno.setEsMayorEdad(true);
        else alumno.setEsMayorEdad(false);
        return alumno;
    }
}
