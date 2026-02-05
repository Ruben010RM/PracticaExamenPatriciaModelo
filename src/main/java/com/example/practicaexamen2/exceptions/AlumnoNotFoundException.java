package com.example.practicaexamen2.exceptions;

public class AlumnoNotFoundException extends RuntimeException {
    //Excepcion personalizada que tiene dos constructores, uno sin parametros con mensaje 
    //por defecto, y uno parametrizado
    public AlumnoNotFoundException(String messagge){
        super(messagge);
    }
    public AlumnoNotFoundException(){
        super("Couldn't find the student");
    }
}
