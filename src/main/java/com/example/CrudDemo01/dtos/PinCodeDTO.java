package com.example.CrudDemo01.dtos;


import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PinCodeDTO { //request
    private String pinCode;
    private Long cityId;
   // private Long stateId;
}
