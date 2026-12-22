package com.pathik.springsecuritydemo.service;

import com.pathik.springsecuritydemo.dto.UserRegisterRequestDto;
import com.pathik.springsecuritydemo.dto.UserRegisterResponseDto;
import com.pathik.springsecuritydemo.entity.Role;
import com.pathik.springsecuritydemo.entity.User;
import com.pathik.springsecuritydemo.repository.RoleRepo;
import com.pathik.springsecuritydemo.repository.UserRepo;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private static UserRepo userRepo;
    private final RoleRepo roleRepo;
    private static PasswordEncoder passwordEncoder;

    public AuthService(UserRepo userRepo, RoleRepo roleRepo, PasswordEncoder passwordEncoder){
        this.userRepo = userRepo;
        this.roleRepo = roleRepo;
        this.passwordEncoder = passwordEncoder;
    }

    public UserRegisterResponseDto register(UserRegisterRequestDto RegisterRequestDto){

        User user = new User();
        user.setUsername(RegisterRequestDto.getUsername());

        String encodedPassword =
                passwordEncoder.encode(RegisterRequestDto.getPassword());
        user.setPassword(encodedPassword);
        user.setEnabled(true);

        Role role = roleRepo.findByName("ROLE_USER").get();

        user.getRoles().add(role);

        userRepo.save(user);

        UserRegisterResponseDto responseDto = new UserRegisterResponseDto();

        responseDto.setUsername(user.getUsername());
        responseDto.setMessage("user saved Successfully");

        return responseDto;
    }

}
