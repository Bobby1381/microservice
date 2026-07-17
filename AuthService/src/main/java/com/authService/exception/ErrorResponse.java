package com.authService.exception;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.http.HttpStatus;

import java.time.LocalDateTime;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ErrorResponse {
    private String  message;
    private HttpStatus status;
    private LocalDateTime timeStamp;

    public ErrorResponse(String message,HttpStatus status){
        this.message=message;
        this.status=status;
        this.timeStamp=LocalDateTime.now();
    }


}
