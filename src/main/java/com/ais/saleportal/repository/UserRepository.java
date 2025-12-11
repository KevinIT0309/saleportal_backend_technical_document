package com.ais.saleportal.repository;

import com.ais.saleportal.domain.User;
import com.ais.saleportal.domain.enumeration.RoleName;
import com.ais.saleportal.domain.enumeration.UserType;
import io.vavr.control.Option;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;
import java.util.Set;

@Repository
public interface UserRepository extends JpaRepository <User,Long> {

    Option<User> findByUsernameOrEmail(String username, String email);

    Option<User> findByUsername(String username);

    Option<User> findByEmail(String email);

    Option<User> findByPhone(String phone);


    Optional<User> findBySapCustomerId(String sapCustomerId);

//    Option<User> findBySapCustomerId(String sapCustomerId);

    List<User> findAllBySapCustomerId(String sapCustomerId);

    Option<User> findBySapCustomerIdAndId(String sapCustomerId, Long id);

    Optional<User> findByIdAndUserType(Long id, UserType userType);

    List<User> findByIdIn(List<Long> idList);

    List<User> findByIdInAndRolesRoleName(List<Long> idList, RoleName roleName);

    List<User> findAllBySapCustomerIdIn(List<String> sapCustomerIdList);

    Page<User> findAll(Pageable pageable);

    Set<User> findAllByGroupsId(Long id);

    Option<User> findByIdAndRolesRoleName(Long id, RoleName roleCustomer);

    Optional<User> findBySapCustomerIdAndRolesRoleName(String sapCustomerId, RoleName roleCustomer);
}

