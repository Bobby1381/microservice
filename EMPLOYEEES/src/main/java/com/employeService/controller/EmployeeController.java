package com.employeService.controller;

import com.employeService.Dto.EmployeeDto;
import com.employeService.repository.EmployeeRepo;
import com.employeService.service.EmployeeService;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/employee")
public class EmployeeController {

    private final EmployeeService employeeService;
    private final ModelMapper modelMapper;

    public EmployeeController(EmployeeService employeeService, ModelMapper modelMapper) {
        this.employeeService = employeeService;
        this.modelMapper = modelMapper;
    }


    @PostMapping("/add")
    public ResponseEntity<EmployeeDto>create(@RequestBody EmployeeDto employeeDto){
        EmployeeDto result=employeeService.create(employeeDto);
        return new ResponseEntity<>(result, HttpStatus.CREATED);
    }

    @PutMapping("/update")
    public ResponseEntity<EmployeeDto>update(@RequestBody EmployeeDto employeeDto){
        EmployeeDto update=employeeService.update(employeeDto);
        return new ResponseEntity<>(update,HttpStatus.OK);
    }
    @GetMapping("/{empId}")
    public ResponseEntity<EmployeeDto>getById(@PathVariable Long empId){
        EmployeeDto getById=employeeService.getById(empId);
        return new ResponseEntity<>(getById,HttpStatus.OK);
    }
    @GetMapping("/all")
    public ResponseEntity<List<EmployeeDto>>getAll(){
        List<EmployeeDto>getAll=employeeService.getAll();
        return new ResponseEntity<>(getAll,HttpStatus.OK);
    }

}
