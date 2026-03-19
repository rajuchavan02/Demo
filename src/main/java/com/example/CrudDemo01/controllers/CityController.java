package com.example.CrudDemo01.controllers;


import com.example.CrudDemo01.dtos.CityDTO;
import com.example.CrudDemo01.entities.City;
import com.example.CrudDemo01.services.CityService;
import com.example.CrudDemo01.services.CityServiceImp;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/city")
@RequiredArgsConstructor
public class CityController {

    private final CityService cityService;

    @GetMapping
    public ResponseEntity<Page<CityDTO>> getAllCity(
            @RequestBody(required = false) CityDTO cityDTO,
            @RequestParam(required = false, defaultValue = "0") int page,
            @RequestParam(required = false, defaultValue = "5") int size,
            @RequestParam (required = false ,defaultValue = "id")String sortBy,
            @RequestParam (required = false, defaultValue = "ASC")String sortDir) {

        Sort sort =null;
        if (sortDir.equalsIgnoreCase("ASC")){
            sort = Sort.by(sortBy).ascending();
        }else {
            sort = Sort.by(sortBy).descending();
        }
        Pageable pageable = PageRequest.of(page, size, sort);

        Page<CityDTO> cities= cityService.getAllCity(cityDTO,pageable);
        return ResponseEntity.ok(cities);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CityDTO> getCityById(@PathVariable Long id) {
            CityDTO city =  cityService.getCityById(id);
            return ResponseEntity.ok(city);
    }

    @PostMapping
    public ResponseEntity<CityDTO> createCity(@RequestBody CityDTO cityDto) {
        CityDTO city= cityService.insertCityRecord(cityDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(city);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CityDTO> updateCityById(@PathVariable Long id, @RequestBody CityDTO cityDto) {
            CityDTO city= cityService.updateCityById(id, cityDto);
        return ResponseEntity.ok(city);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteCityById(@PathVariable Long id) {
        cityService.deleteRecordOfCityById(id);
        return ResponseEntity.noContent().build();
    }
}