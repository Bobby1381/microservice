package com.addressService.Dto;

import com.addressService.Model.AddressType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class AddressRequestDto {
    private Long id;
    private String city;
    private String state;
    private String pincode;
    private AddressType addressType;
}
