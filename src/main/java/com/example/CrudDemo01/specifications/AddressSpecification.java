package com.example.CrudDemo01.specifications;

import com.example.CrudDemo01.dtos.AddressDTO;
import com.example.CrudDemo01.entities.*;
import jakarta.persistence.criteria.Join;
import org.springframework.data.jpa.domain.Specification;

public class AddressSpecification {

    // Master method (builds all filters)
    public static Specification<Address> buildAddressSpecification(AddressDTO addressDTO,Address address) {

        return Specification
                .where(hasPinCode(addressDTO.getPinCodeId()))
//                .and(hasCityId(addressDTO.getCityId()))
//                .and(hasCityName(address.getCity().getCityName()))
//                .and(hasStateId(addressDTO.getStateId()))
//                .and(hasStateName(address.getState().getStateName()))
                .and(hasStudentId(addressDTO.getStudentId()));
    }

    // ---------- Individual Filters ----------

    public static Specification<Address> hasPinCode(Long pinCodeId) {
        return (root, query, cb) -> {
            if (pinCodeId == null) return cb.conjunction();
            return cb.equal(root.get("pinCode").get("id"), pinCodeId);
        };
    }

    public static Specification<Address> hasCityId(Long cityId) {
        return (root, query, cb) -> {
            if (cityId == null) return cb.conjunction();
            return cb.equal(root.get("city").get("id"), cityId);
        };
    }

    public static Specification<Address> hasCityName(String cityName) {
        return (root, query, cb) -> {
            if (cityName == null || cityName.isBlank()) return cb.conjunction();

            Join<Address, City> cityJoin = root.join("city");
            return cb.like(
                    cb.lower(cityJoin.get("cityName")),
                    "%" + cityName.toLowerCase() + "%"
            );
        };
    }

    public static Specification<Address> hasStateId(Long stateId) {
        return (root, query, cb) -> {
            if (stateId == null) return cb.conjunction();
            return cb.equal(root.get("state").get("id"), stateId);
        };
    }

    public static Specification<Address> hasStateName(String stateName) {
        return (root, query, cb) -> {
            if (stateName == null || stateName.isBlank()) return cb.conjunction();

            Join<Address, State> stateJoin = root.join("state");
            return cb.like(
                    cb.lower(stateJoin.get("stateName")),
                    "%" + stateName.toLowerCase() + "%"
            );
        };
    }

    public static Specification<Address> hasStudentId(Long studentId) {
        return (root, query, cb) -> {
            if (studentId == null) return cb.conjunction();
            return cb.equal(root.get("student").get("id"), studentId);
        };
    }
}
