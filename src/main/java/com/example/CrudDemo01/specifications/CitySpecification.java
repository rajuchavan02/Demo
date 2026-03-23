package com.example.CrudDemo01.specifications;

import com.example.CrudDemo01.dtos.CityDTO;
import com.example.CrudDemo01.entities.City;
import com.example.CrudDemo01.entities.State;
import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.JoinType;
import jakarta.persistence.criteria.Root;
import org.springframework.data.jpa.domain.Specification;

public class CitySpecification {

    //  One method to call all above specifications
    public static Specification<City> buildCitySpecification(CityDTO cityDTO) {
        return Specification
                .where(cityNameContains(cityDTO.getCityName()))
                .and(hasStateId(cityDTO.getStateId()))
                .and(hasStateName(cityDTO.getCityName()));
//                .and(stateNameLike(cityDTO.))
    }

    // Filter by city name (LIKE)
    public static Specification<City> cityNameContains(String search) {
        return (root, query, cb) -> {
            if (search == null || search.isBlank()) {
                return cb.conjunction();
            }

            return cb.like(cb.lower(root.get("cityName")),
                    "%" + search.toLowerCase() + "%"
            );
        };
    }

    // Filter by state id
    public static Specification<City> hasStateId(Long stateId) {
        return (root, query, cb) -> {
            if (stateId == null) {
                return cb.conjunction();
            }

            return cb.equal(root.get("state").get("id"), stateId);
        };
    }

    // Filter by state name (JOIN)
    public static Specification<City> hasStateName(String stateName) {
        return (root, query, cb) -> {
            if (stateName == null || stateName.isBlank()) {
                return cb.conjunction();
            }

            Join<City, State> stateJoin = root.join("state");
            return cb.equal(
                    cb.lower(stateJoin.get("stateName")),
                    stateName.toLowerCase()
            );
        };
    }

    public static Specification<City> stateNameLike(String stateName){
        return (root, query, cb) ->{
            if (stateName==null || stateName.isBlank()){
                return cb.conjunction();
            }
            Join<City,State> state = stateJoin(root);
            return cb.like(
                    cb.lower(state.get("stateName")),
                    "%"+ stateName.toLowerCase()+ "%"
            );
        };
    }

    public static Join<City ,State> stateJoin(Root<City> root){
        return root.join("state", JoinType.LEFT);

    }


}
