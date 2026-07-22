package com.sandes.soundfy.exception;

public class EnvVarNotFoundException extends RuntimeException
{
    public EnvVarNotFoundException(String message) {
        super(message);
    }
}
