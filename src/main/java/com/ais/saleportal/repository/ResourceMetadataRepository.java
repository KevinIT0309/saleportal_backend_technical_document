package com.ais.saleportal.repository;

import com.ais.saleportal.domain.ResourceMetadata;
import com.ais.saleportal.domain.enumeration.ResourceType;
import io.vavr.control.Option;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ResourceMetadataRepository extends JpaRepository<ResourceMetadata, Long> {

   Option<ResourceMetadata> findByFsFileName(String fsFileName);

   List<ResourceMetadata> findAllByResourceType(ResourceType resourceType);
}
