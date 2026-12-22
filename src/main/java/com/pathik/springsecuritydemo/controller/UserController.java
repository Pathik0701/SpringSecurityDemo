package com.pathik.springsecuritydemo.controller;

import com.pathik.springsecuritydemo.dto.UserRegisterRequestDto;
import com.pathik.springsecuritydemo.dto.UserRegisterResponseDto;
import com.pathik.springsecuritydemo.service.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/user")
public class UserController {

    private AuthService authService;

    public UserController(AuthService authService){
        this.authService = authService;
    }

    @GetMapping("/hello")
    public String sayHello(Authentication authentication){
        return "helloo, you are logged in " + authentication.getName();
    }

    @PostMapping("/register")
    public ResponseEntity<UserRegisterResponseDto> register(
            @RequestBody UserRegisterRequestDto requestDto) {
        UserRegisterResponseDto userRegisterResponseDto
                = authService.register(requestDto);
        return ResponseEntity.ok(userRegisterResponseDto);
    }

}
