package com.alok.insurance_policy_management.controller;

import com.alok.insurance_policy_management.entity.User;
import com.alok.insurance_policy_management.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@CrossOrigin("*")
public class AuthController {

    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public User register(@RequestBody User user) {
        return userService.register(user);
    }


@PostMapping("/login")
public User login(@RequestBody User user) {

    User foundUser = userService.login(
            user.getEmail(),
            user.getPassword()
    );

    System.out.println("Found User = " + foundUser);

    return foundUser;
}
}