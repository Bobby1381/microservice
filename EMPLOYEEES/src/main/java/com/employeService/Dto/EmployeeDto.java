package com.employeService.Dto;


import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EmployeeDto {
    private Long empId;
    private String empName;
    private String empCompanyName;
    @JsonInclude(JsonInclude.Include.NON_NULL)
    private List<AddressDto> addressDtoList;
}
