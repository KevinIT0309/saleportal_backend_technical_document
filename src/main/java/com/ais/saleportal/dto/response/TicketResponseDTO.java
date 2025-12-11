package com.ais.saleportal.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TicketResponseDTO {
    private Long id;
    private String name;
    private String userName;
    private Boolean isEnabled;
    private String objectType;
    private String phone;
    private String location;
    private String content;
    private String createdDate;
}
