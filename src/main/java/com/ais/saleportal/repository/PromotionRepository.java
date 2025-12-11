package com.ais.saleportal.repository;

import com.ais.saleportal.domain.Promotion;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PromotionRepository extends JpaRepository<Promotion, Long> {

   List<Promotion> findAllByGroupsUsersId(Long id, Pageable pageable);

}
