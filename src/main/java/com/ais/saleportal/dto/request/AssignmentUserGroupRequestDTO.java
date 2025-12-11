package com.ais.saleportal.dto.request;

import io.vavr.collection.List;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotNull;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AssignmentUserGroupRequestDTO {

    @NotNull
    private Long id;

    @NotNull
    private List<Long> userIds;

}
