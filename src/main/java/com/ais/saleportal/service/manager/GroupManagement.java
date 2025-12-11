package com.ais.saleportal.service.manager;

import com.ais.saleportal.domain.Group;
import com.ais.saleportal.domain.User;
import com.ais.saleportal.domain.enumeration.RoleName;
import com.ais.saleportal.dto.request.AssignmentUserGroupRequestDTO;
import com.ais.saleportal.dto.request.GroupCreateRequestDTO;
import com.ais.saleportal.errors.ErrorSingle;
import com.ais.saleportal.repository.GroupRepository;
import com.ais.saleportal.repository.UserRepository;
import com.ais.saleportal.service.manager.mapper.CentralMapper;
import com.ais.saleportal.util.SecurityUtil;
import io.vavr.collection.List;
import io.vavr.control.Option;
import io.vavr.control.Try;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import lombok.val;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Slf4j
public class GroupManagement {

    private final GroupRepository groupRepository;
    private final UserRepository userRepository;
    private final CentralMapper centralMapper;

    public GroupManagement(GroupRepository groupRepository, UserRepository userRepository, CentralMapper centralMapper) {
        this.groupRepository = groupRepository;
        this.userRepository = userRepository;
        this.centralMapper = centralMapper;
    }

    public List<Group> list() {
        return List.ofAll(groupRepository.findAll());
    }

    @Transactional
    public Try<Group> create(GroupCreateRequestDTO dto) {

        UserDetails userDetails = SecurityUtil.getCurrentCredential();
        if (userDetails == null){
            return Try.failure(new Exception("No authentication info"));
        }
        Group group = centralMapper.createGroup(dto);
        group.setCreatedBy(userDetails.getUsername());
        return Try.of(() -> groupRepository.save(group))
        .orElse(() -> Try.failure(new ErrorSingle(true, "Error creating group")));
    }

    @Transactional
    public Try<AssignUsersToGroupBO> assignUserGroup(AssignmentUserGroupRequestDTO dto) {
        return Try.of(() -> {
            // Check user group existence
            val group = Option
               .ofOptional(groupRepository.findById(dto.getId()))
               .getOrElseThrow(() -> new ErrorSingle(false, "User Group not found"));

            log.debug("group {}", group);

            val userIdReqs = dto.getUserIds();
            log.debug("userIdReqs: {}", userIdReqs);

            // Fetch valid users from DB (Must be customers)
            val validUserReqs = List.ofAll(
               userRepository.findByIdInAndRolesRoleName(userIdReqs.asJava(), RoleName.ROLE_CUSTOMER));
            val validUserIdReqs = validUserReqs.map(User::getId).toSet();

            log.debug("validUserIdReqs: {}", validUserIdReqs);

            // Fetch current assigned users from DB
            val groupUserDbs = List.ofAll(group.getUsers());
            val groupUserDbIds = groupUserDbs.map(User::getId).toSet();

            log.debug("groupUserDbIds: {}", groupUserDbIds);

            // Do assign/unassign(ing)
            // Users to be assigned are the users that are contained inside validUserReqs but not inside groupUserDbs
            val assignedUsers = validUserReqs.filter(user -> !groupUserDbIds.contains(user.getId()));
            // Users to be unassigned are the users that are contained inside groupUserDbs but not inside validUserReqs
            val unassignedUsers = groupUserDbs.filter(user -> !validUserIdReqs.contains(user.getId()));
            group.addUsers(assignedUsers.asJava());
            group.removeUsers(unassignedUsers.asJava());

            // Update entity
            val updatedGroup = groupRepository.save(group);

            // Compute invalid user ids
            val invalidUserIds = userIdReqs.filter(userId -> !validUserIdReqs.contains(userId));

            return new AssignUsersToGroupBO(
               updatedGroup,
               List.ofAll(assignedUsers),
               List.ofAll(unassignedUsers),
               invalidUserIds.toList());
        });
    }

    @Transactional
    public Try<Boolean> deleteGroup(Long id) {
        return Try.of(() -> {
            val deletedGroup = groupRepository.findById(id)
               .orElseThrow(() -> new ErrorSingle(false, "User Group not found"));
            deletedGroup.removeAllUsers();
            deletedGroup.removeAllPromotions();
            groupRepository.delete(deletedGroup);
            return true;
        });
    }


    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public static class AssignUsersToGroupBO {
        private Group group;
        private List<User> assignedUsers;
        private List<User> unassignedUsers;
        private List<Long> invalidUserIds;
    }

}
