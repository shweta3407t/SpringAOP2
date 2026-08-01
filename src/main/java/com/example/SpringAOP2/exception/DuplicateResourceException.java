package com.example.SpringAOP2.exception;

public class DuplicateResourceException extends  RuntimeException{

    public  DuplicateResourceException(String message){
        super(message);
    }
}
