package com.ais.saleportal.dto.request;

import com.ais.saleportal.domain.enumeration.Language;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CustomerUpdateRequestDTO {

    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    private String address;
    private String language;
    private String currentPassword;
    private String newPassword;

}
