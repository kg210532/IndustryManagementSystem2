package com.example.industrymanagementsystem.dto;

import lombok.Data;

@Data
public class LoginResponseDTO {

    private String token;

    private Long id;

    private String username;

    private String email;

    private String role;

    public LoginResponseDTO(String token, Long id, String username, String email, String role) {
        this.token = token;
        this.id = id;
        this.username = username;
        this.email = email;
        this.role = role;
    }
}
