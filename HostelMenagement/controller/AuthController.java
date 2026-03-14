package com.example.me.HostelMenagement.controller;

import com.example.me.HostelMenagement.Security.AuthService;
import com.example.me.HostelMenagement.dto.LoginRequestDto;
import com.example.me.HostelMenagement.dto.LoginResponceDto;
import com.example.me.HostelMenagement.dto.SignUpRequestDto;
import com.example.me.HostelMenagement.dto.SignupResponseDto;
import com.example.me.HostelMenagement.repositry.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<LoginResponceDto> login(@RequestBody LoginRequestDto loginRequestDto) {
        return ResponseEntity.ok(authService.login(loginRequestDto));
    }
    @PostMapping("/signup")
    public ResponseEntity<SignupResponseDto> signup(@RequestBody SignUpRequestDto signupRequesteDto) {
        return ResponseEntity.ok(authService.signup(signupRequesteDto));
    }
}
