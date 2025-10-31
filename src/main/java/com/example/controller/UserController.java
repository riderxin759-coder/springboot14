package com.example.controller;


import com.example.entity.User;
import com.example.service.UserService;
import jakarta.annotation.Resource;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
@RestController
public class UserController {
    @Resource
    UserService userService;
    @GetMapping("/user/{id}")
    User selectById(@PathVariable int id)
    {
        return userService.selectById(id);
    }
}
