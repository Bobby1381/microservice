package com.apiGateway.Controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class FallbackController {
    @GetMapping("/employeefallbackMethod")
    public ResponseEntity<String> employeeFallback() {
        return ResponseEntity
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body("Employee Service is down");
    }

    @GetMapping("/addressfallbackMethod")
    public ResponseEntity<String> addressFallback() {
        return ResponseEntity
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body("Address Service is down");
    }

}
