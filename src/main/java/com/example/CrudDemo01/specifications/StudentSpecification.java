package com.example.CrudDemo01.specifications;

import com.example.CrudDemo01.dtos.StudentDTO;
import com.example.CrudDemo01.entities.*;
import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.JoinType;
import org.springframework.data.jpa.domain.Specification;

public class StudentSpecification {

    // 🔹 Master builder
    public static Specification<Student> buildStudentSpecification(StudentDTO studentDTO) {
        return Specification
                .where(hasName(studentDTO.getName()))
                .and(hasEmail(studentDTO.getEmail()))
                .and(hasPhone(studentDTO.getPhone()));
//                .and(hasCityName(address.getCity().getCityName()))
//                .and(hasStateName(address.getState().getStateName()));
    }


    public static Specification<Student> hasName(String name) {
        return (root, query, cb) -> {
            if (name == null || name.isBlank()) {
                return cb.conjunction();
            }
            return cb.like(
                    cb.lower(root.get("name")),
                    "%" + name.toLowerCase() + "%"
            );
        };
    }

    public static Specification<Student> hasEmail(String email) {
        return (root, query, cb) -> {
            if (email == null || email.isBlank()) {
                return cb.conjunction();
            }
            return cb.equal(
                    cb.lower(root.get("email")),
                    email.toLowerCase()
            );
        };
    }

    public static Specification<Student> hasPhone(String phone) {
        return (root, query, cb) -> {
            if (phone == null || phone.isBlank()) {
                return cb.conjunction();
            }
            return cb.equal(root.get("phone"), phone);
        };
    }

    public static Specification<Student> hasCityName(String cityName) {
        return (root, query, cb) -> {
            if (cityName == null || cityName.isBlank()) {
                return cb.conjunction();
            }

            query.distinct(true); // important when using OneToMany

            Join<Student, Address> addressJoin =
                    root.join("addressList", JoinType.LEFT);

            Join<Address, City> cityJoin =
                    addressJoin.join("city", JoinType.LEFT);

            return cb.like(
                    cb.lower(cityJoin.get("cityName")),
                    "%" + cityName.toLowerCase() + "%"
            );
        };
    }

    public static Specification<Student> hasStateName(String stateName) {
        return (root, query, cb) -> {
            if (stateName == null || stateName.isBlank()) {
                return cb.conjunction();
            }

            query.distinct(true);

            Join<Student, Address> addressJoin =
                    root.join("addressList", JoinType.LEFT);

            Join<Address, State> stateJoin =
                    addressJoin.join("state", JoinType.LEFT);

            return cb.like(
                    cb.lower(stateJoin.get("stateName")),
                    "%" + stateName.toLowerCase() + "%"
            );
        };
    }
}
