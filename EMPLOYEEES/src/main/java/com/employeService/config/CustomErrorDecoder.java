package com.employeService.config;

import com.employeService.exception.CustomException;
import com.employeService.exception.ErrorResponse;
import com.fasterxml.jackson.databind.ObjectMapper;
import feign.Response;
import feign.codec.ErrorDecoder;

import java.io.IOException;
import java.io.InputStream;

public class CustomErrorDecoder implements ErrorDecoder {
    @Override
    public Exception decode(String s, Response response) {
        ObjectMapper objectMapper=new ObjectMapper();
        objectMapper.findAndRegisterModules();

        try {
            InputStream inputStream=response.body().asInputStream();
            ErrorResponse errorResponse=objectMapper.readValue(inputStream, ErrorResponse.class);
            return new CustomException(errorResponse.getMessage());

        } catch (IOException e) {
            throw new RuntimeException("INTERNAL_SERVER_ERROR");
        }
    }
}
