package com.example.CrudDemo01.mappers;

import com.example.CrudDemo01.dtos.PinCodeDTO;
import com.example.CrudDemo01.entities.City;
import com.example.CrudDemo01.entities.PinCode;
import com.example.CrudDemo01.entities.State;

public class PinCodeMapper {

    public static PinCode dtoToEntity(PinCodeDTO pinCodeDto, City city){
        PinCode pinCode = new PinCode();
        pinCode.setPinCode(pinCodeDto.getPinCode());
        pinCode.setCity(city);
//        pinCode.setState(state);
        return pinCode;
    }

    public static PinCodeDTO entityToDto(PinCode pinCode){
        PinCodeDTO pinCodeDto = new PinCodeDTO();
        pinCodeDto.setPinCode(pinCode.getPinCode());
        pinCodeDto.setCityId(pinCode.getCity().getId());
//        pinCodeDto.setStateId(pinCode.getState().getId());
        return pinCodeDto;
    }
    public static void updatePinCodeEntity(PinCode pinCode, PinCodeDTO pinCodeDto, City city){
        pinCode.setPinCode(pinCodeDto.getPinCode());
        pinCode.setCity(city);
//        pinCode.setState(state);
    }
}
