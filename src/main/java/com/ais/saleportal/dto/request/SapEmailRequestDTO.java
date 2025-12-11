package com.ais.saleportal.dto.request;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class SapEmailRequestDTO {
    private String Fullname;
    private String Username;
    private String Phonenumber;
    private String Area;
    private String Content;
}
