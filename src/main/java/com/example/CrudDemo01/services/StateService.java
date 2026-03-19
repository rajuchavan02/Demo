package com.example.CrudDemo01.services;

import com.example.CrudDemo01.dtos.StateDTO;
import com.example.CrudDemo01.entities.State;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface StateService {

    public Page<StateDTO> getAllRecordOfState(String search,Pageable pageable);

    StateDTO getStateRecordById(Long id);

    StateDTO insertNewStateRecord(StateDTO stateDto);

    StateDTO updateStateRecordById(Long id, StateDTO stateDto);

    void deleteStateRecordById(Long id);

    State getStateEntityById(Long id);

}
