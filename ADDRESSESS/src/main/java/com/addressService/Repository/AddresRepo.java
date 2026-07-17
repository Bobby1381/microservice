package com.addressService.Repository;

import com.addressService.Model.Address;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AddresRepo extends JpaRepository<Address,Long> {
    List<Address> findByEmpId(Long empId);
}
