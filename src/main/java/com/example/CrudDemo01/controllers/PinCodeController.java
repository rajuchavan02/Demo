package com.example.CrudDemo01.controllers;

import com.example.CrudDemo01.dtos.PinCodeDTO;
import com.example.CrudDemo01.services.PinCodeService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/pin-code")
@RequiredArgsConstructor
public class PinCodeController {


    private final PinCodeService pinCodeService;
    @GetMapping()
    public ResponseEntity<Page<PinCodeDTO>> getAllPineCode(
            @RequestBody (required = false)PinCodeDTO pinCodeDTO,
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
            Page<PinCodeDTO> pinCodePage= pinCodeService.getAllPineCode(pinCodeDTO,pageable);
            return ResponseEntity.ok(pinCodePage);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PinCodeDTO> getPinCodeById(@PathVariable long id){
        PinCodeDTO pinCode= pinCodeService.getPinCodeById(id);
        return ResponseEntity.ok(pinCode);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePinCodeById(@PathVariable Long id){
            pinCodeService.deletePineCodeById(id);
            return ResponseEntity.notFound().build();
    }

    @PostMapping()
    public ResponseEntity<PinCodeDTO> createPinCode(@RequestBody PinCodeDTO pinCodeDto){
       PinCodeDTO pinCode= pinCodeService.createdPinCode(pinCodeDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(pinCode);
    }

    @PutMapping("/{id}")
    public ResponseEntity<PinCodeDTO> updatedPinCodeById(@PathVariable long id , @RequestBody PinCodeDTO pinCodeDto){
          PinCodeDTO pinCode=  pinCodeService.updatePinById(id,pinCodeDto);
            return ResponseEntity.ok(pinCode);
    }

}
