package com.angularspringbootecommerce.backend.dtos.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MessageResponse {
    private String sessionId;
    private UserResponse sender;
    private UserResponse receiver;
    private String content;
    private String timestamp;
}
