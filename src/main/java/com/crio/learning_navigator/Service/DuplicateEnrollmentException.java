package com.crio.learning_navigator.Service;

public class DuplicateEnrollmentException extends RuntimeException{
    public DuplicateEnrollmentException(String message){
        super(message);
    }
}
