package com.angularspringbootecommerce.backend.controllers;

import com.angularspringbootecommerce.backend.models.mysql.Role;
import com.angularspringbootecommerce.backend.repository.RoleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/test")
public class Test {

    @Autowired
    RoleRepository roleRepository;
    @PostMapping
    public List<Role> test() {
        // Chỉ trả lại dữ liệu bạn gửi
       return roleRepository.findAll();
    }
}
