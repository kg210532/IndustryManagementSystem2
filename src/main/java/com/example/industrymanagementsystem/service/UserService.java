package com.example.industrymanagementsystem.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.industrymanagementsystem.entity.User;

public interface UserService extends IService<User> {
    User findByUsername(String username);
    User findByEmail(String email);
    boolean existsByUsername(String username);
    boolean existsByEmail(String email);
    User register(String username, String password, String email);
    User login(String username, String password);
    String generateToken(String username);
}
