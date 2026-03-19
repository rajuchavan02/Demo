package com.example.CrudDemo01.services;

import com.example.CrudDemo01.advice.ResourceNotFoundException;
import com.example.CrudDemo01.dtos.PinCodeDTO;
import com.example.CrudDemo01.entities.City;
import com.example.CrudDemo01.entities.PinCode;
import com.example.CrudDemo01.entities.State;
import com.example.CrudDemo01.mappers.PinCodeMapper;
import com.example.CrudDemo01.repositorys.CityRepository;
import com.example.CrudDemo01.repositorys.PinCodeRepository;
import com.example.CrudDemo01.repositorys.StateRepository;
import com.example.CrudDemo01.specifications.PinCodeSpecification;
import lombok.RequiredArgsConstructor;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
public class PinCodeServiceImpl implements PinCodeService {

    private final PinCodeRepository pinCodeRepo;
    private final CityService cityService;
    private final StateService stateService;

    public Page<PinCodeDTO> getAllPineCode(PinCodeDTO pinCodeDTO, Pageable pageable) {
        return pinCodeRepo.findAll(PinCodeSpecification.buildPinCodeSpecification(pinCodeDTO), pageable)
                .map(PinCodeMapper::entityToDto);
    }

    public PinCodeDTO getPinCodeById(long id) {
       PinCode pinCode=  pinCodeRepo.findById(id).orElseThrow(()-> new ResourceNotFoundException("Pin code Not Found"+ id));
         return PinCodeMapper.entityToDto(pinCode);
    }

    public void deletePineCodeById(Long id) {
        if (!pinCodeRepo.existsById(id)) {
            throw new ResourceNotFoundException("PinCode not found");
        }
        pinCodeRepo.deleteById(id);
    }

    public PinCodeDTO createdPinCode(PinCodeDTO pinCodeDto) {
        City city = cityService.getCityEntityById(pinCodeDto.getCityId());

//        State state = stateService.getStateEntityById(pinCodeDto.getStateId());

        PinCode pinCode = PinCodeMapper.dtoToEntity(pinCodeDto, city);
        PinCode saved = pinCodeRepo.save(pinCode);

        return PinCodeMapper.entityToDto(saved);
    }

    public PinCodeDTO updatePinById(long id, PinCodeDTO pinCodeDto) {

        PinCode pinCode = pinCodeRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("PinCode Not Found"));

        City city = cityService.getCityEntityById(pinCodeDto.getCityId());

//        State state = stateService.getStateEntityById(pinCodeDto.getStateId());

        PinCodeMapper.updatePinCodeEntity(pinCode, pinCodeDto, city);
        PinCode updated = pinCodeRepo.save(pinCode);

        return PinCodeMapper.entityToDto(updated);
    }

    @Override
    public PinCode getPinCodeEntityById(Long id) {
        return pinCodeRepo.findById(id).orElseThrow(()-> new ResourceNotFoundException("PinCode Not Found"));
    }

}
