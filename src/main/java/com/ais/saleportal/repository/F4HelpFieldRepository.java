package com.ais.saleportal.repository;

import com.ais.saleportal.domain.F4HelpField;
import com.ais.saleportal.domain.enumeration.ObjectType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface F4HelpFieldRepository extends JpaRepository<F4HelpField,Long> {

    List<F4HelpField> findByObjectType(ObjectType objectType);
}
