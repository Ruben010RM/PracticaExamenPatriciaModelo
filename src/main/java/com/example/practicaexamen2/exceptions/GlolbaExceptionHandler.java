package com.example.practicaexamen2.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import lombok.Data;

//Esta clase se encargara de capturar las excepciones que indquemos en los handlers(podemos tener una generica tambien)
//sustituyendo los trycatch
//Aun asi se pueden seguir usando y tienen priordad sobre el handler
@RestControllerAdvice
public class GlolbaExceptionHandler {
    
    @ExceptionHandler(AlumnoNotFoundException.class)
    public ResponseEntity<?> handeAlumnoNotFoundEx(AlumnoNotFoundException ex, WebRequest request){
        ErrorBody error = new ErrorBody(HttpStatus.NOT_FOUND.value(), ex.getMessage(), request.getDescription(false));
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }

    // Genérica (cualquier excepción no capturada antes)
    @ExceptionHandler(Exception.class)
    public ResponseEntity<?> handleGenericEx(Exception ex, WebRequest request) {
        ErrorBody error = new ErrorBody(
                HttpStatus.INTERNAL_SERVER_ERROR.value(),
                ex.getMessage(),
                request.getDescription(false)
        );
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
    }
}

//Estructura que devolvere en todos los Body de las excepciones para mantener un estandar
@Data
class ErrorBody {

    private int status;
    private String message;
    private String path;

    public ErrorBody(int status, String message, String path) {
        this.status = status;
        this.message = message;
        this.path = path;
    }
}