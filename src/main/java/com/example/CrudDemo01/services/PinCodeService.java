package com.example.CrudDemo01.services;

import com.example.CrudDemo01.dtos.PinCodeDTO;
import com.example.CrudDemo01.entities.PinCode;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface PinCodeService {
    Page<PinCodeDTO> getAllPineCode(PinCodeDTO pinCodeDTO, Pageable pageable);

    PinCodeDTO getPinCodeById(long id);

    void deletePineCodeById(Long id);

    PinCodeDTO createdPinCode(PinCodeDTO pinCodeDto);

    PinCodeDTO updatePinById(long id, PinCodeDTO pinCodeDto);

    PinCode getPinCodeEntityById(Long id);

}
