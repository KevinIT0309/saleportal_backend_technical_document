package com.ais.saleportal.service.endservice;

import com.ais.saleportal.domain.Group;
import com.ais.saleportal.domain.User;
import com.ais.saleportal.dto.request.AssignmentUserGroupRequestDTO;
import com.ais.saleportal.dto.request.GroupCreateRequestDTO;
import com.ais.saleportal.service.manager.GroupManagement;
import com.ais.saleportal.service.manager.GroupManagement.AssignUsersToGroupBO;
import io.vavr.collection.List;
import io.vavr.control.Option;
import io.vavr.control.Try;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


@Service
public class GroupWebService {

    private final GroupManagement groupManagement;
    private final GroupDTOMapper groupDTOMapper;

    public GroupWebService(GroupManagement groupManagement, GroupDTOMapper groupDTOMapper){
        this.groupManagement = groupManagement;
        this.groupDTOMapper = groupDTOMapper;
    }

    @Transactional
    public List<GroupDTO> list() {
        return groupManagement.list()
           .map(groupDTOMapper::toGroupDTO);
    }

    public Try<Group> create(GroupCreateRequestDTO dto) {
        return groupManagement.create(dto);
    }

    @Transactional
    public Try<AssignUsersToGroupDTO> assignUserGroup(AssignmentUserGroupRequestDTO dto) {
        return groupManagement.assignUserGroup(dto).map(groupDTOMapper::toAssignUsersToGroupDTO);
    }

    public Try<Boolean> deleteGroup(Long id) {
        return groupManagement.deleteGroup(id);
    }

    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public static class GroupDTO {
        private Long id;
        private String name;
        private String description;
        private List<Long> currentUserIds;
    }

    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public static class AssignUsersToGroupDTO {
        private Long groupId;

        private List<Long> currentUserIds;

        private List<Long> assignedUserIds;
        private List<Long> unassignedUserIds;
        private List<Long> invalidUserIds;

    }

    @Mapper(componentModel = "spring")
    public static abstract class GroupDTOMapper {

        @Mapping(target = "currentUserIds", expression = "java( toCurrentUserIds(group) )")
        public abstract GroupDTO toGroupDTO(Group group);

        @Mapping(target = "groupId", source = "group.id")
        @Mapping(target = "currentUserIds", expression = "java( toCurrentUserIds(bo) )")
        @Mapping(target = "assignedUserIds", expression = "java( toAssignedUserIds(bo) )")
        @Mapping(target = "unassignedUserIds", expression = "java( toUnassignedUserIds(bo) )")
        @Mapping(target = "invalidUserIds", expression = "java( toInvalidUserIds(bo) )")
        public abstract AssignUsersToGroupDTO toAssignUsersToGroupDTO(AssignUsersToGroupBO bo);

        protected List<Long> toCurrentUserIds(Group group) {
            return Option.of(group.getUsers())
               .toList()
               .flatMap(users -> List.ofAll(users).map(User::getId));
        }

        protected List<Long> toCurrentUserIds(AssignUsersToGroupBO bo) {
            return Option.of(bo.getGroup().getUsers())
               .toList()
               .flatMap(users -> List.ofAll(users).map(User::getId));
        }

        protected List<Long> toAssignedUserIds(AssignUsersToGroupBO bo) {
            return bo.getAssignedUsers()
               .map(User::getId);
        }

        protected List<Long> toUnassignedUserIds(AssignUsersToGroupBO bo) {
            return bo.getUnassignedUsers()
               .map(User::getId);
        }

        protected List<Long> toInvalidUserIds(AssignUsersToGroupBO bo) {
            return bo.getInvalidUserIds().toList();
        }

    }
}
