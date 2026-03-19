package com.example.CrudDemo01.services;

import com.example.CrudDemo01.advice.ResourceNotFoundException;
import com.example.CrudDemo01.dtos.CityDTO;
import com.example.CrudDemo01.entities.City;
import com.example.CrudDemo01.entities.State;
import com.example.CrudDemo01.mappers.CityMapper;
import com.example.CrudDemo01.repositorys.CityRepository;
import com.example.CrudDemo01.specifications.CitySpecification;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CityServiceImp implements CityService {

    private final CityRepository cityRepo;
    private final StateService stateService;

    public CityDTO insertCityRecord(CityDTO cityDto) {

        State state = stateService.getStateEntityById(cityDto.getStateId());

        City city = CityMapper.dtoToEntity(cityDto, state);

        City saved = cityRepo.save(city);
        return CityMapper.entityToDto(saved);
    }

    public Page<CityDTO> getAllCity(CityDTO cityDTO, Pageable pageable) {
        return cityRepo
                .findAll(CitySpecification.buildCitySpecification(cityDTO), pageable)
                .map(CityMapper::entityToDto);
    }

    public CityDTO getCityById(Long id) {
        City city = cityRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("City not found"));

        return CityMapper.entityToDto(city);
    }


    public CityDTO updateCityById(Long id, CityDTO cityDto) {
        City city = cityRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("City Not Found"));

        State state = stateService.getStateEntityById(cityDto.getStateId());

        CityMapper.updateCityEntity(city, cityDto, state);
        City updated = cityRepo.save(city);

        return CityMapper.entityToDto(updated);
    }


    public void deleteRecordOfCityById(Long id) {
        if (!cityRepo.existsById(id)) {
            throw new ResourceNotFoundException("City not found");
        }
        cityRepo.deleteById(id);
    }

    @Override
    public City getCityEntityById(Long id) {
        return cityRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("City Not Found"));
    }

}
