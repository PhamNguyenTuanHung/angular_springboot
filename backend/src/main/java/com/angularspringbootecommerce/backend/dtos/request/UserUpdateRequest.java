package com.angularspringbootecommerce.backend.dtos.request;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Data
@Setter
@Getter
public class UserUpdateRequest {
    String name;
    String lastname;
    LocalDate dob;
}
