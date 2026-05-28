package com.rohan.appointment_system.service;

import com.rohan.appointment_system.entity.User;
import com.rohan.appointment_system.repository.UserRepository;
import com.rohan.appointment_system.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    public String login(String email, String password) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        if (!passwordEncoder.matches(password,
                user.getPassword())) {

            throw new RuntimeException("Invalid Password");
        }

        return JwtUtil.generateToken(email);
    }
}