package com.example.CrudDemo01.controllers;


import com.example.CrudDemo01.dtos.AddressDTO;
import com.example.CrudDemo01.entities.Address;
import com.example.CrudDemo01.services.AddressService;
import com.example.CrudDemo01.services.AddressServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/address")
@RequiredArgsConstructor
public class AddressController {

    private final AddressService addressService;

    @PostMapping
    public ResponseEntity<List<AddressDTO>> createAddress(@RequestBody AddressDTO addressDto) {
        List<AddressDTO> addressList = addressService.insertAddress(addressDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(addressList);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAddressById(@PathVariable Long id) {
        addressService.deleteById(id);
        return ResponseEntity.notFound().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<AddressDTO> updateAddressById(
            @PathVariable long id,
            @RequestBody AddressDTO addressDto
    ) {
        AddressDTO address = addressService.updatedById(id, addressDto);
        return ResponseEntity.ok(address);
    }

    @GetMapping("/{id}")
    public ResponseEntity<AddressDTO> getAddressById(@PathVariable Long id) {
        AddressDTO address = addressService.getAddressById(id);
        return ResponseEntity.ok(address);
    }


    @GetMapping
    public ResponseEntity<Page<AddressDTO>> getalladdresdeta(
            @RequestBody(required = false) AddressDTO addressDTO,
            @RequestBody(required = false) Address address,
            @RequestParam(required = false, defaultValue = "0") int page,
            @RequestParam(required = false, defaultValue = "5") int size,
            @RequestParam(required = false, defaultValue = "id") String sortBy,
            @RequestParam(required = false, defaultValue = "ASC") String sortDir) {

        Sort sort = null;
        if (sortDir.equalsIgnoreCase("ASC")) {
            sort = Sort.by(sortBy).ascending();
        } else {
            sort = Sort.by(sortBy).descending();
        }
        Pageable pageable = PageRequest.of(page, size, sort);

        Page<AddressDTO> addressPage = addressService.getAllAddress(addressDTO, address, pageable);
        return ResponseEntity.ok(addressPage);
    }
}
