package com.springboot.projectquiz.controller;

import com.springboot.projectquiz.Entities.User;
import com.springboot.projectquiz.dao.UserDao;
import com.springboot.projectquiz.dto.LoginRequest;
import com.springboot.projectquiz.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private UserDao userDao;

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @PostMapping("/register")
    public String register(@RequestBody User user){

        user.setPassword(passwordEncoder.encode(user.getPassword()));
        userDao.save(user);
        return "User Registered";
    }

    @PostMapping("/login")
    public String login(@RequestBody LoginRequest request){

        User user = userDao.findByUsername(request.getUsername()).orElseThrow(() -> new RuntimeException("User not Found"));

        if(passwordEncoder.matches(request.getPassword(), user.getPassword())){
            return jwtUtil.generateToken(user.getUsername());
        }

        return "Invalid Credentials";
    }

}
