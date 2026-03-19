package com.example.CrudDemo01.dtos;

import lombok.Getter;
import lombok.Setter;
import java.util.List;

@Getter
@Setter
public class StudentDTO {
//    private Long id;
    private String name;
    private String email;
    private String phone;
    private List<AddressDTO> addressList;
}

