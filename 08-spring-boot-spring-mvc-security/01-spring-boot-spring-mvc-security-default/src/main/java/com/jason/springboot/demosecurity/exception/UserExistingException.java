package com.jason.springboot.demosecurity.exception;

public class UserExistingException extends Exception{
    public UserExistingException(String username) {
        super("User: " +username+" existing");
    }

    @Override
    public String toString() {
        return "UserExistingException{" +
                "message='" + this.getMessage() + '\'' +
                '}';
    }
}

