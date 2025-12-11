package com.ais.saleportal.dto.request;

import com.ais.saleportal.domain.enumeration.ObjectType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotNull;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class NotificationCreateRequestDTO {

    @NotNull
    private ObjectType objectType;

    private String objectID;

    private String shortMessage;

    private String description;

    private String sapCustomerId;

}
