package com.example.CrudDemo01.specifications;

import com.example.CrudDemo01.entities.State;
import org.springframework.data.jpa.domain.Specification;

public class StateSpecification {

    public static Specification<State> hasStateName(String search) {
        return (root, query, cb) -> {
            if (search == null || search.trim().isEmpty()) {
                return cb.conjunction(); // no filtering
            }
            return cb.like(
                    cb.lower(root.get("stateName")),
                    "%" + search.toLowerCase() + "%"
            );
        };
    }
}

