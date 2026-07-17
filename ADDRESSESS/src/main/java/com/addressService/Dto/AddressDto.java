package com.addressService.Dto;

import com.addressService.Model.AddressType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AddressDto {
    private Long id;
    private Long empId;
    private String city;
    private String state;
    private String pincode;
    private AddressType addressType;
}
