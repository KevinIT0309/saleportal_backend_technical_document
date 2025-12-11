package com.ais.saleportal.repository;

import com.ais.saleportal.domain.F4HelpPossibleEntry;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface F4HelpPossibleEntryRepository extends JpaRepository<F4HelpPossibleEntry,Long> {


   long deleteAllByF4HelpFieldId(Long id);


}
