package com.hibernate.crud.exception;

public class DuplicateOwnerFoundException extends Exception{
    public DuplicateOwnerFoundException(String message){
        super(message);
    }
}
