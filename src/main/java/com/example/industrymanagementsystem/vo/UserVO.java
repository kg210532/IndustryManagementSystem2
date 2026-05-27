package com.example.industrymanagementsystem.vo;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class UserVO {

    private Long id;

    private String username;

    private String email;

    private String role;

    private Boolean enabled;

    private LocalDateTime createdAt;
}
