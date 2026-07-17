package com.addressService.Controller;

import com.addressService.Dto.AddressDto;
import com.addressService.Dto.AddressRequest;
import com.addressService.Model.Address;
import com.addressService.Service.AddressService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/address")
public class AddressController {

    @Autowired
    private AddressService addressService;
    @PostMapping ("/add")
    public ResponseEntity<List<AddressDto>>addAddress(@RequestBody AddressRequest addressRequest){
        List<AddressDto> addressDtos = addressService.saveAddress(addressRequest);
        return new ResponseEntity<>(addressDtos, HttpStatus.CREATED);

    }
    @PutMapping("/update")
    public ResponseEntity<List<AddressDto>> updateAddress(@RequestBody AddressRequest addressRequest){
        List<AddressDto>addressDtos=addressService.updateAddress(addressRequest);
        return new ResponseEntity<>(addressDtos,HttpStatus.OK);
    }
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String>deleteById(@PathVariable Long id){
         addressService.deleteById(id);
        return new ResponseEntity<>("deleted successful",HttpStatus.OK);
    }
    @GetMapping("/getaddressByid/{empId}")
    public ResponseEntity<List<AddressDto>>getSingleAddress(@PathVariable Long empId){
        List<AddressDto> singleAddressById = addressService.getSingleAddressById(empId);
        return new ResponseEntity<>(singleAddressById,HttpStatus.OK);

    }
    @GetMapping("/all")
    public ResponseEntity<List<AddressDto>>getAlladdress(){
        List<AddressDto> allAddressById = addressService.getAllAddress();
        return new ResponseEntity<>(allAddressById,HttpStatus.OK);
    }
}
