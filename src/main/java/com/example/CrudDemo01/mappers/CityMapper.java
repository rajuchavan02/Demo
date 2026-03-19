package com.example.CrudDemo01.mappers;

import com.example.CrudDemo01.dtos.CityDTO;
import com.example.CrudDemo01.entities.City;
import com.example.CrudDemo01.entities.State;

public class CityMapper {

    public static City dtoToEntity(CityDTO cityDto, State state){
        City city = new City();
        city.setCityName(cityDto.getCityName());
        city.setState(state);
        return city;
    }
    public static CityDTO entityToDto(City city){
        CityDTO cityDto = new CityDTO();
        cityDto.setCityName(city.getCityName());
        cityDto.setStateId(city.getState().getId());
        return cityDto;
    }

    public static void updateCityEntity(City city, CityDTO cityDto, State state){
        city.setCityName(cityDto.getCityName());
        city.setState(state);
    }
}
