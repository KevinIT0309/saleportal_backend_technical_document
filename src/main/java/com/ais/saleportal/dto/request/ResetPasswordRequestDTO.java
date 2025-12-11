package com.ais.saleportal.dto.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ResetPasswordRequestDTO {

    @NotNull
    @NotBlank(message = "tên người dùng không được trống")
    @Size(min = 3, max = 50)
    @NotEmpty(message = "tên người dùng không được trống")
    private String username;

    @NotNull @NotBlank(message = "mật khẩu không được trống")
    @Size(min = 6, max = 100)
    @NotEmpty(message = "mật khẩu không được trống")
    private String currentPassword;

    @NotNull @NotBlank(message = "mật khẩu mới không được trống")
    @Size(min = 6, max = 100)
    @NotEmpty(message = "mật khẩu mới không được trống")
    private String newPassword;

    @NotNull @NotBlank(message = "xác nhận mật khẩu mới không được trống")
    @Size(min = 6, max = 100)
    @NotEmpty(message = "xác nhận mật khẩu mới không được trống")
    private String newPasswordConfirm;

}
