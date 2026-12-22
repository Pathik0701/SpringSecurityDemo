package com.pathik.springsecuritydemo.service;

import com.pathik.springsecuritydemo.entity.Role;
import com.pathik.springsecuritydemo.repository.RoleRepo;
import com.pathik.springsecuritydemo.repository.UserRepo;
import org.springframework.stereotype.Service;

@Service
public class RoleService {

    private RoleRepo roleRepo;

    public RoleService(RoleRepo roleRepo){
        this.roleRepo = roleRepo;
    }

    public void addRole(Role role){
        roleRepo.save(role);
    }
}
