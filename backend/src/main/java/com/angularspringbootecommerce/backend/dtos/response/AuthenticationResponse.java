package com.angularspringbootecommerce.backend.dtos.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class AuthenticationResponse {
    String accessToken;
    String refreshToken;
    UserResponse user;
}
