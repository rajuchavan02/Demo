package com.example.CrudDemo01.mappers;

import com.example.CrudDemo01.dtos.StateDTO;
import com.example.CrudDemo01.entities.State;

public class StateMapper {
    // Entity to dto
    public static StateDTO entityToDto(State state){
        StateDTO stateDto = new StateDTO();
        stateDto.setStateName(state.getStateName());
        return stateDto;
    }


    // dto to entity
    public static State dtoToEntity(StateDTO stateDto){
        State state = new State();
        state.setStateName(stateDto.getStateName());
        return state;
    }

    public static void updateEntity(State state, StateDTO stateDto){
        state.setStateName(stateDto.getStateName());
    }
}
