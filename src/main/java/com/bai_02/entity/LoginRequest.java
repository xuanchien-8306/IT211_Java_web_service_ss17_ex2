package com.bai_02.entity;

import lombok.Data;

@Data
public class LoginRequest {
    private String username;
    private String password;
}