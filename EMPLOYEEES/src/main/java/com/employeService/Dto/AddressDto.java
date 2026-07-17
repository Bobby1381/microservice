package com.employeService.Dto;

import com.employeService.Model.AddressType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class AddressDto {
    private Long id;
    private Long empId;
    private String city;
    private String state;
    private String pincode;
    private AddressType addressType;
}
