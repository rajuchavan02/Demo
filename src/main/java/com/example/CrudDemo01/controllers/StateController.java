package com.example.CrudDemo01.controllers;

import com.example.CrudDemo01.dtos.StateDTO;
import com.example.CrudDemo01.entities.State;
import com.example.CrudDemo01.services.StateService;
import com.example.CrudDemo01.services.StateServiceImpl;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/state")
@RequiredArgsConstructor
public class StateController {

    private final StateService stateService;

    @GetMapping
    @Operation(summary = "Search state", description = "return the list of the state")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200" ,description = "state Fetch Susseccfully"),
            @ApiResponse(responseCode = "400",description = "Invalid state")
    })
    public ResponseEntity<Page<StateDTO>> getAllStateRecord(
            @RequestParam(required = false) String search,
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
        Page<StateDTO> stateDTOS = stateService.getAllRecordOfState(search,pageable);
        return ResponseEntity.ok(stateDTOS);
    }

    @GetMapping("/{id}")

    public ResponseEntity<StateDTO> getStatedById(@PathVariable Long id){
            StateDTO state= stateService.getStateRecordById(id);
            return ResponseEntity.ok(state);
    }

    @PostMapping
    public ResponseEntity<StateDTO> createState(@RequestBody StateDTO stateDto){
            StateDTO state=  stateService.insertNewStateRecord(stateDto);
            return ResponseEntity.ok(state);
    }

    @PutMapping("/{id}")
    public ResponseEntity<StateDTO> updateStateById(@PathVariable Long id, @RequestBody StateDTO stateDto){
            StateDTO state=  stateService.updateStateRecordById(id,stateDto);
            return ResponseEntity.ok(state);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteStateById(@PathVariable Long id){
            stateService.deleteStateRecordById(id);

        return ResponseEntity.ok("Data Deleted ");
    }

}
