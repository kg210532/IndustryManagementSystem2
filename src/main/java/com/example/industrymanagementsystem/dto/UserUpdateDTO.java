package com.example.industrymanagementsystem.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class UserUpdateDTO {

    @NotNull(message = "用户ID不能为空")
    private Long id;

    @Size(min = 2, max = 50, message = "用户名长度必须在2-50之间")
    private String username;

    @Email(message = "邮箱格式不正确")
    private String email;

    private String role;

    private Boolean enabled;
}
