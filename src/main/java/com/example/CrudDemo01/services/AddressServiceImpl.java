package com.example.CrudDemo01.services;

import com.example.CrudDemo01.advice.ResourceNotFoundException;
import com.example.CrudDemo01.dtos.AddressDTO;
import com.example.CrudDemo01.entities.*;
import com.example.CrudDemo01.mappers.AddressMapper;
import com.example.CrudDemo01.repositorys.*;
import com.example.CrudDemo01.specifications.AddressSpecification;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import java.util.Collections;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AddressServiceImpl implements AddressService {

    private final AddressRepository addressRepo;
    private final PinCodeService pinCodeService;
    private final CityService cityService;
    private final StateService stateService;
    private final StudentService studentService;

    public List<AddressDTO> insertAddress(AddressDTO addressDto) {

        PinCode pinCode = pinCodeService.getPinCodeEntityById(addressDto.getPinCodeId());

//        City city = cityService.getCityEntityById(addressDto.getCityId());
//
//        State state = stateService.getStateEntityById(addressDto.getStateId());

        Student student = studentService.getStudentEntityById(addressDto.getStudentId());

        Address address = AddressMapper.dtoToEntity(pinCode,student);

        Address save = addressRepo.save(address);
        return Collections.singletonList(AddressMapper.entityToDto(save));
    }

    public void deleteById(Long id) {
        if (!addressRepo.existsById(id)) {
            throw new ResourceNotFoundException("Address not found");
        }
        addressRepo.deleteById(id);
    }

    public AddressDTO updatedById(long id, AddressDTO addressDto) {

        Address address = addressRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Address Not Found"));

        PinCode pinCode = pinCodeService.getPinCodeEntityById(addressDto.getPinCodeId());

//        City city = cityService.getCityEntityById(addressDto.getCityId());
//
//        State state = stateService.getStateEntityById(addressDto.getStateId());

        Student student = studentService.getStudentEntityById(addressDto.getStudentId());

        AddressMapper.updateAddressEntity(address,pinCode,student);

        Address updated = addressRepo.save(address);
        return AddressMapper.entityToDto(updated);
    }

    public AddressDTO getAddressById(Long id) {
        Address address = addressRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Address Id is Not Found" + id));
        return AddressMapper.entityToDto(address);
    }

    public Page<AddressDTO> getAllAddress(AddressDTO addressDTO, Address address, Pageable pageable) {
        return addressRepo.findAll(
                AddressSpecification.buildAddressSpecification(addressDTO, address), pageable)
                .map(AddressMapper::entityToDto);
    }

//    @Override
//    public Address getAddressEntityById(Long id) {
//        return addressRepo.findById(id).orElseThrow(()-> new ResourceNotFoundException("Address Not Found"));
//    }
}
