package com.example.CrudDemo01.advice;

public class BadRequestException extends RuntimeException{
    public BadRequestException(String message){
        super(message);
    }
}
