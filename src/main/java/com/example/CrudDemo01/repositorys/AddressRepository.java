package com.example.CrudDemo01.repositorys;

import com.example.CrudDemo01.entities.Address;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface AddressRepository extends JpaRepository
        <Address,Long>, JpaSpecificationExecutor<Address> {
}
