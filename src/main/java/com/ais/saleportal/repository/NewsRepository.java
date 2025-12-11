package com.ais.saleportal.repository;

import com.ais.saleportal.domain.News;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface NewsRepository extends JpaRepository<News,Long>, JpaSpecificationExecutor<News> {

}
