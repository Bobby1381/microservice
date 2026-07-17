package com.addressService.Config;

import com.addressService.Exception.BadRequestException;
import com.addressService.Exception.CustomException;
import com.addressService.Exception.ErrorResponse;
import com.fasterxml.jackson.databind.ObjectMapper;
import feign.Response;
import feign.codec.ErrorDecoder;

import java.io.IOException;
import java.io.InputStream;

public class CustomErrorDecoder implements ErrorDecoder {
    @Override
    public Exception decode(String s, Response response) {
        int status = response.status();
        if(status==503){
            throw new BadRequestException("Employee Service Down");
        }
        ObjectMapper objectMapper=new ObjectMapper();
        objectMapper.findAndRegisterModules();

        try {
            InputStream inputStream = response.body().asInputStream();
            ErrorResponse errorResponse = objectMapper.readValue(inputStream, ErrorResponse.class);
            return new CustomException(errorResponse.getMessage(),errorResponse.getStatus());
        } catch (IOException e) {
            throw new CustomException("INTERNAL SERVER ERROR");
        }

    }
}
