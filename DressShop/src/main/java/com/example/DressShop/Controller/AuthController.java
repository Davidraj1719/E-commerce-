package com.example.DressShop.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.DressShop.Dao.*;
import com.example.DressShop.Model.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    UserRepo users;

    @Autowired
    PasswordEncoder pass;

    @PostMapping("/register")
    public User register(@RequestBody User user) {
        user.setPassword(pass.encode(user.getPassword()));
        return users.save(user);
    }
}
