package com.addressService.Client;

import com.addressService.Dto.EmployeeDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "EMPLOYEE-SERVICE")
public interface EmployeeClient {
    @GetMapping("/employee/{empId}")
    EmployeeDto getById(@PathVariable Long empId);


}