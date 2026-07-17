package com.addressService.Service;

import com.addressService.Dto.AddressDto;
import com.addressService.Dto.AddressRequest;

import java.util.List;

public interface AddressService {
    List<AddressDto> saveAddress(AddressRequest addressRequest);
    List<AddressDto> updateAddress(AddressRequest addressRequest);
    List<AddressDto> getSingleAddressById(Long id);
    void deleteById(Long id);
    List<AddressDto>getAllAddress();

}
