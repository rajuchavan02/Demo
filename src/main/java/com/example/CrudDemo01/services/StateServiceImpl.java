package com.example.CrudDemo01.services;

import com.example.CrudDemo01.advice.ResourceNotFoundException;
import com.example.CrudDemo01.dtos.StateDTO;
import com.example.CrudDemo01.entities.State;
import com.example.CrudDemo01.mappers.StateMapper;
import com.example.CrudDemo01.repositorys.StateRepository;
import com.example.CrudDemo01.specifications.StateSpecification;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class StateServiceImpl implements StateService {

    private final StateRepository stateRepo;

    @Override
    public Page<StateDTO> getAllRecordOfState(String search, Pageable pageable) {
        return stateRepo
                .findAll(StateSpecification.hasStateName(search), pageable)
                .map(StateMapper::entityToDto);
    }

    public StateDTO getStateRecordById(Long id) {
        State state= stateRepo.findById(id).orElseThrow(()-> new ResourceNotFoundException("State not found with id"+ id));
        return StateMapper.entityToDto(state);
    }

    public StateDTO insertNewStateRecord(StateDTO stateDto) {
        State state = StateMapper.dtoToEntity(stateDto);
        State saved = stateRepo.save(state);
        return StateMapper.entityToDto(saved);
    }

    public StateDTO updateStateRecordById(Long id, StateDTO stateDto) {
        State existing = stateRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("State not found"));

        StateMapper.updateEntity(existing, stateDto);
        State updated = stateRepo.save(existing);

        return StateMapper.entityToDto(updated);
    }

    public void deleteStateRecordById(Long id) {
        stateRepo.deleteById(id);
    }

    @Override
    public State getStateEntityById(Long id) {
        return stateRepo.findById(id).orElseThrow(()-> new ResourceNotFoundException("State Not Found"));
    }
}
