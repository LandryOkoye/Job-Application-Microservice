package com.LandryOkoye.microservices.JobService.exception;

public class ResourceNotFoundException extends RuntimeException{
    public ResourceNotFoundException(String message){
            super(message);
    }
}
