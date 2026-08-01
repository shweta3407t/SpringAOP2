package com.example.SpringAOP2.exception;

public class ResourceNotFoundException extends  RuntimeException {

    public  ResourceNotFoundException(String message){
        super(message);
    }
}
