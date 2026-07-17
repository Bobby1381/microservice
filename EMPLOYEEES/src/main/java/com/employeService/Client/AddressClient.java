package com.employeService.Client;

import com.employeService.Dto.AddressDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@FeignClient(name = "ADDRESS-SERVICE")
public interface AddressClient {
    @GetMapping("/address/getaddressByid/{empId}")
    List<AddressDto> getSingleAddress(@PathVariable Long empId);
}
