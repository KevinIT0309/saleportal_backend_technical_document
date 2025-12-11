package com.ais.saleportal.dto.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LoginRequestDTO {

    @NotNull @NotBlank(message = "Tên người dùng không được để trống")
    @Size(min = 3, max = 30)
    @NotEmpty(message = "Tên người dùng không được để trống")
    private String username;

    @NotNull @NotBlank(message = "Mật khẩu không được để trống")
    @Size(min = 6, max = 100, message = "Mật khẩu tối thiểu 6 ký tự")
    @NotEmpty(message = "Mật khẩu không được để trống")
    private String password;

}
