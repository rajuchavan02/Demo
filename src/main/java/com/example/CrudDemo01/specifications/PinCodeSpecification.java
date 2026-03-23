package com.example.CrudDemo01.specifications;

import com.example.CrudDemo01.dtos.PinCodeDTO;
import com.example.CrudDemo01.entities.City;
import com.example.CrudDemo01.entities.PinCode;
import com.example.CrudDemo01.entities.State;
import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.JoinType;
import org.springframework.data.jpa.domain.Specification;

public class PinCodeSpecification {

    public static Specification<PinCode> buildPinCodeSpecification(PinCodeDTO pinCodeDTO){
        return Specification
                .where(hasPinCode(pinCodeDTO.getPinCode()))
                .and(hasCityId(pinCodeDTO.getCityId()));
//                .and(hasSateId(pinCodeDTO.getStateId()));
    }


    public static Specification<PinCode> hasPinCode(String pinCode) {
        return (root, query, cb) -> {
            if (pinCode == null || pinCode.isBlank()) {
                return cb.conjunction();
            }
            return cb.equal(root.get("pinCode"), pinCode);
        };
    }

    public static Specification<PinCode> hasCityId(Long cityId){
        return (root, query, cb) -> {
            if (cityId ==null || cityId==0){
                return cb.conjunction();
            }
            Join<PinCode, City> cityJoin =
                    root.join("city", JoinType.INNER);

            return cb.equal(cityJoin.get("id"), cityId);
        };
    }



    public static Specification<PinCode> hasSateId(Long stateId){
        return (root, query, cb) -> {
            if (stateId==null) {
                return cb.conjunction();
            }
            Join<PinCode, State> stateJoin =
                    root.join("state", JoinType.INNER);

            return cb.equal(stateJoin.get("id"), stateId);
        };
    }


    public static Specification<City> hasStateNameLike(String stateName) {
        return (root, query, cb) -> {
            if (stateName == null || stateName.isBlank()) {
                return cb.conjunction();
            }

            Join<City, State> stateJoin = root.join("state", JoinType.INNER);

            return cb.like(
                    cb.lower(stateJoin.get("stateName")),
                    "%" + stateName.toLowerCase() + "%"
            );
        };
    }


//    public static Specification<City> hasCityName (String cityName){
//        return (root, query, cb) -> {
//        if (cityName ==null || cityName.isBlank()) {
//            cb.conjunction();
//        }
//        return cb.like(cb.lower());
//
//    }

}
