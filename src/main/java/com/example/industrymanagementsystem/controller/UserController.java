package com.example.industrymanagementsystem.controller;

import com.example.industrymanagementsystem.common.Result;
import com.example.industrymanagementsystem.dto.LoginRequestDTO;
import com.example.industrymanagementsystem.dto.LoginResponseDTO;
import com.example.industrymanagementsystem.entity.User;
import com.example.industrymanagementsystem.service.UserService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/login")
    public Result<LoginResponseDTO> login(@RequestBody LoginRequestDTO request) {
        User user = userService.login(request.getUsername(), request.getPassword());
        if (user == null) {
            return Result.error(401, "用户名或密码错误");
        }
        String token = userService.generateToken(user.getUsername());
        LoginResponseDTO response = new LoginResponseDTO(
                token,
                user.getId(),
                user.getUsername(),
                user.getEmail(),
                user.getRole()
        );
        return Result.success(response);
    }
}
