package com.angularspringbootecommerce.backend.controllers;


import com.angularspringbootecommerce.backend.dtos.UserDto;
import com.angularspringbootecommerce.backend.dtos.request.UserUpdateRequest;
import com.angularspringbootecommerce.backend.dtos.response.UserResponse;
import com.angularspringbootecommerce.backend.models.mysql.User;
import com.angularspringbootecommerce.backend.services.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@CrossOrigin(origins = "http://localhost:4200")
@RequestMapping("api/v1/users")
public class UserController {

    private final UserService userService;

    @GetMapping()
    public List<UserResponse> getUsers() {
        return userService.getAllUsers();
    }

    @GetMapping("/{userId}")
    public UserResponse getUserById(@PathVariable String userId, Authentication authentication) {
        return userService.getUserById(userId, authentication);
    }

    @PutMapping("/update/{userId}")
    public UserResponse updateUserById(@PathVariable String userId, @RequestBody UserUpdateRequest userUpdateRequest, Authentication authentication) {
        return userService.updateUserById(userId, userUpdateRequest, authentication);
    }
}
