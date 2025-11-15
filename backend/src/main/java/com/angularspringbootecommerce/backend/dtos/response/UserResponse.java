package com.angularspringbootecommerce.backend.dtos.response;

import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.LocalDate;
import java.util.Set;

@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
@Getter
@Setter
@Builder
public class UserResponse {
    String id;
    String name;
    LocalDate dob;
    private Set<String> roles;

}
