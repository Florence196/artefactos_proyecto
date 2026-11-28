package org.example.artefactos_backend2.exception;

public class RegistroNotFoundException extends RuntimeException{
    public RegistroNotFoundException(String message){
        super(message);
    }
}
