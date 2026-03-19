package com.example.CrudDemo01.services;

import com.example.CrudDemo01.dtos.CityDTO;
import com.example.CrudDemo01.entities.City;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface CityService {
    CityDTO insertCityRecord(CityDTO cityDto);

    Page<CityDTO> getAllCity(CityDTO cityDTO, Pageable pageable);

    CityDTO getCityById(Long id);

    CityDTO updateCityById(Long id, CityDTO cityDto);

    void deleteRecordOfCityById(Long id);

    City getCityEntityById(Long id);

}
