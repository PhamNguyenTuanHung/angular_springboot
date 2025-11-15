package com.angularspringbootecommerce.backend.controllers;

import com.angularspringbootecommerce.backend.dtos.request.AuthenticationRequest;
import com.angularspringbootecommerce.backend.dtos.request.RefreshTokenRequest;
import com.angularspringbootecommerce.backend.dtos.request.UserCreationRequest;
import com.angularspringbootecommerce.backend.dtos.response.*;
import com.angularspringbootecommerce.backend.exceptions.AppException;
import com.angularspringbootecommerce.backend.services.AuthenticationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthenticationController {

    private final AuthenticationService authenticationService;

    @PostMapping("/register")
    public ApiResponse<AuthenticationResponse> register(@Valid @RequestBody UserCreationRequest userCreationRequest)
            throws AppException {
        var data = authenticationService.register(userCreationRequest);
        return ApiResponse.<AuthenticationResponse>builder()
                .data(data)
                .message("Register successful")
                .build();
    }

    @PostMapping("/login")
    public ApiResponse<AuthenticationResponse> login(@Valid @RequestBody AuthenticationRequest authenticationRequest) {

        var data = authenticationService.login(authenticationRequest);
        return ApiResponse.<AuthenticationResponse>builder()
                .data(data)
                .message("Login successful")
                .build();
    }

    @PostMapping("/refresh")
    public ApiResponse<AuthenticationResponse> refresh(@Valid @RequestBody RefreshTokenRequest request) {

        var data = authenticationService.refreshToken(request.getToken());
        return ApiResponse.<AuthenticationResponse>builder()
                .data(data)
                .message("Refresh successful")
                .build();
    }

}
