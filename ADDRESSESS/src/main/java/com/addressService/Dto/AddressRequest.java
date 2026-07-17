package com.addressService.Dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class AddressRequest {
    private Long empId;
    private List<AddressRequestDto>addressRequestDtoList;
}
