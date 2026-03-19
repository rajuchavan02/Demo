package com.example.CrudDemo01.services;

import com.example.CrudDemo01.dtos.AddressDTO;
import com.example.CrudDemo01.entities.Address;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface AddressService {
    List<AddressDTO> insertAddress(AddressDTO addressDto);

    void deleteById(Long id);

    AddressDTO updatedById(long id, AddressDTO addressDto);

    AddressDTO getAddressById(Long id);

    Page<AddressDTO> getAllAddress(AddressDTO addressDTO, Address address, Pageable pageable);

   // Address getAddressEntityById(Long id);
}
