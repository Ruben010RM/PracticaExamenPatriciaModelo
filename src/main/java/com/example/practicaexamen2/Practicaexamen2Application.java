package com.example.practicaexamen2;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.example.practicaexamen2.domains.Alumno;
import com.example.practicaexamen2.domains.Idioma;
import com.example.practicaexamen2.domains.Nota;
import com.example.practicaexamen2.services.AlumnoService;
import com.example.practicaexamen2.services.IdiomaService;
import com.example.practicaexamen2.services.NotaService;

@SpringBootApplication
public class Practicaexamen2Application {

	public static void main(String[] args) {
		SpringApplication.run(Practicaexamen2Application.class, args);
	}
 
	@Bean
	CommandLineRunner init(AlumnoService alumnoService, IdiomaService idiomaService, NotaService notaService){
		return args -> {
			Alumno alumno1 = alumnoService.anadir(new Alumno(null, "Pedrito", 20, true));
			Alumno alumno2 = alumnoService.anadir(new Alumno(null, "Marcos", 12, false));
			Idioma idioma1 = idiomaService.anadir(new Idioma(null, "Ingles"));
			Idioma idioma2 = idiomaService.anadir(new Idioma(null, "Español"));
			notaService.anadir( new Nota(null, alumno1, idioma1,5.0D));
			notaService.anadir( new Nota(null, alumno2, idioma2,10.0D));
		};
	}
}
