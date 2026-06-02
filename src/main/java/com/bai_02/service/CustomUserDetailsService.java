package com.bai_02.service;

import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomUserDetailsService
        implements UserDetailsService {

    @Override
    public UserDetails loadUserByUsername(
            String username)
            throws UsernameNotFoundException {

        return User.builder()
                .username("admin")
                .password("{noop}123456")
                .authorities("ROLE_ADMIN")
                .build();
    }
}