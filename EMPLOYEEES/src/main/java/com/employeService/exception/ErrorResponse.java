package com.employeService.exception;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.http.HttpStatus;

import java.time.LocalDateTime;

@Data
public class ErrorResponse {
    private HttpStatus status;
    private String message;
    private LocalDateTime timestamp;



    public ErrorResponse( String message,HttpStatus status) {
        this.status=status;
        this.message=message;
        this.timestamp=LocalDateTime.now();
    }
}
