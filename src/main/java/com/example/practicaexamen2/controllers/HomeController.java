package com.example.practicaexamen2.controllers;

import org.springframework.web.bind.annotation.RestController;

import com.example.practicaexamen2.dto.AlumnoDto;
import com.example.practicaexamen2.services.AlumnoService;
import com.example.practicaexamen2.services.NotaService;

import jakarta.validation.Valid;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;




@RestController
public class HomeController {
    @Autowired
    NotaService notaService;

    @Autowired
    AlumnoService alumnoService;

    //El body es un map para pasar sol los datos que queramos, como practicamente todo tiene el metodo toString es muy 
    //sencillo de utilizar
    @GetMapping("/aprobado/{id}")
    public ResponseEntity<?> getMethodName(@PathVariable Long id) {
        Map<String, String> respuesta = new HashMap<>();
        respuesta.put("ID", id.toString());
        respuesta.put("Puntuacion", notaService.obtenerNotaMediaPorAlumno(id).toString());
         return ResponseEntity.ok(respuesta);
    }
    
    @PostMapping("/alumno")
    public ResponseEntity<?> postMethodName(@Valid @RequestBody AlumnoDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(alumnoService.anadir(dto));
    }
    
}
