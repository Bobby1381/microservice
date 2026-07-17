package com.authService.exception;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.http.HttpStatus;

@AllArgsConstructor
@NoArgsConstructor

public class ResourceNotFound extends RuntimeException{
    private HttpStatus status;

    public ResourceNotFound(String message){
        super(message);
        this.status=HttpStatus.NOT_FOUND;
    }

    public HttpStatus getStatus() {
        return status;
    }

    public void setStatus(HttpStatus status) {
        this.status = status;
    }
}
