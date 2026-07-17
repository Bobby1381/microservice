package com.addressService.Service.Impl;

import com.addressService.Client.EmployeeClient;
import com.addressService.Dto.AddressDto;
import com.addressService.Dto.AddressRequest;
import com.addressService.Dto.AddressRequestDto;
import com.addressService.Dto.EmployeeDto;
import com.addressService.Exception.ResourceNotFoundException;
import com.addressService.Model.Address;
import com.addressService.Repository.AddresRepo;
import com.addressService.Service.AddressService;
import org.modelmapper.ModelMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.stream.Stream;

@Service
public class AddressServiceImpl implements AddressService {
    @Autowired
    private AddresRepo addresRepo;
    @Autowired
    private ModelMapper modelMapper;

    @Autowired
    private EmployeeClient employeeClient;

    Logger logger= LoggerFactory.getLogger(AddressServiceImpl.class);
    @Override
    public List<AddressDto> saveAddress(AddressRequest addressRequest) {
        employeeClient.getById(addressRequest.getEmpId());
        List<Address>listToSaveAddress=new ArrayList<>();

        List<Address> addresses1 = this.saveToupdateAddress(addressRequest);
        List<Address> addresses = addresRepo.saveAll(addresses1);
        return addresses.stream().map(address->modelMapper.map(address,AddressDto.class)).toList();
    }

    @Override
    public List<AddressDto> updateAddress(AddressRequest addressRequest) {
        List<Address> byEmpId = addresRepo.findByEmpId(addressRequest.getEmpId());
        if(byEmpId.isEmpty()){
            logger.info("employee not found {}",addressRequest.getEmpId());
            logger.info("new address creating");
        }
        List<Address> updateAddressList = this.saveToupdateAddress(addressRequest);
        List<Long> nonNull = updateAddressList.stream().map(Address::getId).filter(Objects::nonNull).toList();
        List<Long> existingId = byEmpId.stream().map(Address::getId).toList();
        List<Long> deleteKArneWaliId = existingId.stream().filter(id -> !nonNull.contains(id)).toList();
        if(!deleteKArneWaliId.isEmpty()){
            addresRepo.deleteAllById(deleteKArneWaliId);
        }
        List<Address> addresses = addresRepo.saveAll(updateAddressList);
        return addresses.stream().map(address -> modelMapper.map(address,AddressDto.class)).toList();


    }

    @Override
    public List<AddressDto> getSingleAddressById(Long empId) {
        List<Address> address = addresRepo.findByEmpId(empId);
        if(address.isEmpty()){
            throw new ResourceNotFoundException("Address not found By this EmpId: "+empId);
        }
        return address.stream()
                .map(add -> modelMapper.map(add, AddressDto.class))
                .toList();
    }

    @Override
    public void deleteById(Long id) {
        Address address = addresRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("address not found by this id: " + id));
        if(address!=null){
            addresRepo.deleteById(id);
        }

    }

    @Override
    public List<AddressDto> getAllAddress() {
        List<Address> all = addresRepo.findAll();
        if(all.isEmpty()){
            throw new ResourceNotFoundException("No address found");
        }
        return all.stream().map(address -> modelMapper.map(address,AddressDto.class)).toList();

    }


    private List<Address>saveToupdateAddress(AddressRequest addressRequest){
        List<Address>addresses=new ArrayList<>();
        for(AddressRequestDto addressRequestDto:addressRequest.getAddressRequestDtoList()){
            Address address=new Address();
            address.setId(addressRequestDto.getId()!=null? addressRequestDto.getId() : null);
            address.setCity(addressRequestDto.getCity());
            address.setState(addressRequestDto.getState());
            address.setPincode(addressRequestDto.getPincode());
            address.setAddressType(addressRequestDto.getAddressType());
            address.setEmpId(addressRequest.getEmpId());
            addresses.add(address);

        }
        return addresses;
    }
}
