package com.example.CrudDemo01.repositorys;

import com.example.CrudDemo01.entities.PinCode;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface PinCodeRepository extends JpaRepository
        <PinCode, Long> , JpaSpecificationExecutor<PinCode> {

}
