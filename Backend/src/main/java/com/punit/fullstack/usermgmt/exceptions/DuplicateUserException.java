package com.punit.fullstack.usermgmt.exceptions;

public class DuplicateUserException extends RuntimeException {
    public DuplicateUserException(String message){

        super(message);
    }
}