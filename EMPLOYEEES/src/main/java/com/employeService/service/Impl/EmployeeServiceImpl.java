package com.employeService.service.Impl;

import com.employeService.Client.AddressClient;
import com.employeService.Dto.AddressDto;
import com.employeService.Dto.EmployeeDto;
import com.employeService.Model.Employee;
import com.employeService.exception.BadRequestException;
import com.employeService.exception.ResourceNotFoundException;
import com.employeService.repository.EmployeeRepo;
import com.employeService.service.EmployeeService;
import org.modelmapper.ModelMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.lang.module.ResolutionException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Service
public class EmployeeServiceImpl implements EmployeeService {
    private final ModelMapper modelMapper;
    private final EmployeeRepo employeeRepo;
    private final AddressClient addressClient;
    Logger log= LoggerFactory.getLogger(EmployeeServiceImpl.class);
    public EmployeeServiceImpl(ModelMapper modelMapper, EmployeeRepo employeeRepo, AddressClient addressClient) {
        this.modelMapper = modelMapper;
        this.employeeRepo = employeeRepo;
        this.addressClient = addressClient;
    }


    @Override
    public EmployeeDto create(EmployeeDto employeeDto) {
        if(employeeDto.getEmpId()==null){
            throw new BadRequestException("not null exception");
        }
        Employee employeeDto1=modelMapper.map(employeeDto, Employee.class);
        Employee s=employeeRepo.save(employeeDto1);
        EmployeeDto result=modelMapper.map(s,EmployeeDto.class);
        return result;

    }

    @Override
    public EmployeeDto update(EmployeeDto employeeDto) {
        if(employeeDto.getEmpId()==null){
            throw new BadRequestException("Id null please enter id");
        }
        employeeRepo.findById(employeeDto.getEmpId()).orElseThrow(()->new ResourceNotFoundException("user not found"));
        Employee employee=modelMapper.map(employeeDto,Employee.class);
        Employee employeeDto1=employeeRepo.save(employee);
        return modelMapper.map(employeeDto1,EmployeeDto.class);
    }

    @Override
    public EmployeeDto getById(Long empId) {
        Employee employee = employeeRepo.findById(empId).orElseThrow(() -> new ResourceNotFoundException("Employee not Found"));
        List<AddressDto>addressDtoList=new ArrayList<>();
        EmployeeDto dto = modelMapper.map(employee, EmployeeDto.class);

        try {

            addressDtoList =
                    addressClient.getSingleAddress(employee.getEmpId());

            if (addressDtoList != null && !addressDtoList.isEmpty()) {
                dto.setAddressDtoList(addressDtoList);
            }

        } catch (Exception e) {
            log.error("not found address relevent to this employee id: {}",empId);
        }
        return dto;

    }

    @Override
    public List<EmployeeDto> getAll() {
        List<Employee>employee=employeeRepo.findAll();
        if(employee.isEmpty()){
            throw  new ResourceNotFoundException("Emplty Employee");
        }
        List<EmployeeDto>employeeDtos=employee.stream().map(emplo->modelMapper.map(emplo,EmployeeDto.class)).toList();

       List<EmployeeDto>response=new ArrayList<>();
       for(EmployeeDto empolye:employeeDtos){
           List<AddressDto>addressDtoList=new ArrayList<>();
           try{
               addressDtoList =addressClient.getSingleAddress(empolye.getEmpId());
               empolye.setAddressDtoList(addressDtoList);
           } catch (RuntimeException e) {
               log.error("not found address by this is {}",empolye.getEmpId());
           }
           response.add(empolye);
       }
       return response;
    }
}
