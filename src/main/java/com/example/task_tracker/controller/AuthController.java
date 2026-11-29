package com.example.task_tracker.controller;

import com.example.task_tracker.entity.User;
import com.example.task_tracker.repository.UserRepository;
import com.example.task_tracker.util.JwtUtil;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    private final AuthenticationManager authenticationManager;

    public AuthController(UserRepository userRepository , PasswordEncoder passwordEncoder, JwtUtil jwtUtil ,
                          AuthenticationManager authenticationManager){
        this.userRepository=userRepository;
        this.passwordEncoder=passwordEncoder;
        this.jwtUtil = jwtUtil;
        this.authenticationManager = authenticationManager;
    }
    @PostMapping("/register")
    public String register(@RequestBody User user){
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        userRepository.save(user);
        return "User created successfully!";
    }

    @PostMapping("/login")
    public String login(@RequestBody User user){
      authenticationManager.authenticate(
              new UsernamePasswordAuthenticationToken(user.getUsername() , user.getPassword())
      );
      return jwtUtil.generateToken(user.getUsername());
    }
}
