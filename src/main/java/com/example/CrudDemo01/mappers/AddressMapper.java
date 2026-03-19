package com.example.CrudDemo01.mappers;

import com.example.CrudDemo01.dtos.AddressDTO;
import com.example.CrudDemo01.entities.*;

public class AddressMapper {
    public static Address dtoToEntity(PinCode pinCode,Student student){
        Address address = new Address();
        address.setPinCode(pinCode);
//        address.setCity(city);
//        address.setState(state);
        address.setStudent(student);
        return address;
    }

    public static AddressDTO entityToDto(Address address){
        AddressDTO addressDto = new AddressDTO();
        addressDto.setPinCodeId(address.getPinCode().getId());
//        addressDto.setCityId(address.getCity().getId());
//        addressDto.setStateId(address.getState().getId());
        addressDto.setStudentId(address.getStudent().getId());
        return addressDto;
    }
    public static void updateAddressEntity(Address address, PinCode pinCode,Student student){

        address.setPinCode(pinCode);
//        address.setCity(city);
//        address.setState(state);
        address.setStudent(student);
    }
}
