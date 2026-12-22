package com.pathik.springsecuritydemo.controller;

import com.pathik.springsecuritydemo.dto.LoginRequestDto;
import com.pathik.springsecuritydemo.dto.LoginResponseDto;
import com.pathik.springsecuritydemo.service.JwtService;
import org.springframework.core.io.ResourceLoader;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private JwtService jwtService;

    private AuthenticationManager authenticationManager;

    private ResourceLoader resourceLoader;

    public AuthController(ResourceLoader resourceLoader,
                          AuthenticationManager authenticationManager,
                          JwtService jwtService){
        this.resourceLoader = resourceLoader;
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
    }

    @PostMapping("/login")
    public LoginResponseDto login(
            @RequestBody LoginRequestDto loginRequestDto){
        Authentication authenticationRequest =
                new UsernamePasswordAuthenticationToken(
                        loginRequestDto.getUsername(),
                        loginRequestDto.getPassword()
                );

        Authentication authentication =
                authenticationManager.authenticate(authenticationRequest);

        String Token = jwtService.generateToken(authentication);

        return new LoginResponseDto(Token);
    }
}
