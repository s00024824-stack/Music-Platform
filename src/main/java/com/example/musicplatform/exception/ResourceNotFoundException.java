package com.example.musicplatform.exception;

public class ResourceNotFoundException extends  RuntimeException {
    public ResourceNotFoundException (String message) {
        super(message);
    }
}
