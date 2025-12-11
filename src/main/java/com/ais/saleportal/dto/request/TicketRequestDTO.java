package com.ais.saleportal.dto.request;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TicketRequestDTO {
    private String name;
    private String userName;
    private String phone;
    private String location;
    private String objectType;
    private String content;
}
