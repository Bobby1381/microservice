package com.employeService.service;

import com.employeService.Dto.EmployeeDto;

import java.util.List;

public interface EmployeeService {
    EmployeeDto create(EmployeeDto employeeDto);

    EmployeeDto update(EmployeeDto employeeDto);

    EmployeeDto getById(Long empId);

    List<EmployeeDto> getAll();
}
