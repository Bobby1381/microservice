package com.apiGateway.Exception;

import org.springframework.http.HttpStatus;

public class BadRequestException extends RuntimeException{

    private String message;
    private HttpStatus status;

    public BadRequestException(String message){
        super(message);
        this.status=HttpStatus.BAD_REQUEST;
    }
    public BadRequestException(String message,HttpStatus status){
        this.message=message;
        this.status=status;
    }
    public HttpStatus getStatus() {
        return status;
    }

    public void setStatus(HttpStatus status) {
        this.status = status;
    }

    @Override
    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
