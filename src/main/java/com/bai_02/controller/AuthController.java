package com.bai_02.controller;

import com.bai_02.jwt.JwtTokenProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private JwtTokenProvider jwtTokenProvider;

    @Autowired
    private UserDetailsService userDetailsService;

    @PostMapping("/login")
    public String login() {

        UserDetails user =
                userDetailsService
                        .loadUserByUsername("admin");

        return jwtTokenProvider.generateToken(user);
    }
}