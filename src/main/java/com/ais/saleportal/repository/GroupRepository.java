package com.ais.saleportal.repository;

import com.ais.saleportal.domain.Group;
import com.ais.saleportal.domain.User;
import com.ais.saleportal.domain.enumeration.RoleName;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Set;

@Repository
public interface GroupRepository extends JpaRepository<Group, Long> {

    Set<Group> findAllByUsersId(Long id);


    List<Group> findByIdIn(List<Long> groupIds);

}
