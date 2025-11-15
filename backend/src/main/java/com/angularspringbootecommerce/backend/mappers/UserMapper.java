package com.angularspringbootecommerce.backend.mappers;

import com.angularspringbootecommerce.backend.dtos.request.UserCreationRequest;
import com.angularspringbootecommerce.backend.dtos.request.UserUpdateRequest;
import com.angularspringbootecommerce.backend.dtos.response.UserResponse;
import com.angularspringbootecommerce.backend.models.mysql.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

import java.util.Arrays;
import java.util.Set;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring")
public interface UserMapper {

    User toUser(UserCreationRequest userCreationRequest);

    @Mapping(target = "firstName", source = "name", qualifiedByName = "getFirstName")
    @Mapping(target = "lastName", source = "name", qualifiedByName = "getLastName")
    User toUser(UserUpdateRequest userUpdateRequest);

    @Mapping(target = "name", expression = "java(user.getFirstName() + \" \" + user.getLastName())")
    @Mapping(target = "roles", expression = "java(mapRoles(user))")
    UserResponse toUserResponse(User user);

    // --- helper methods ---
    default Set<String> mapRoles(User user) {
        return user.getUserRoles().stream()
                .map(ur -> ur.getRole().getName())
                .collect(Collectors.toSet());
    }

    @Named("getFirstName")
    default String getFirstName(String fullName) {
        if (fullName == null || fullName.isEmpty()) return "";
        String[] parts = fullName.trim().split("\\s+");
        return parts[parts.length - 1];
    }

    @Named("getLastName")
    default String getLastName(String fullName) {
        if (fullName == null || fullName.isEmpty()) return "";
        String[] parts = fullName.trim().split("\\s+");
        if (parts.length == 1) return "";
        return String.join(" ", Arrays.copyOf(parts, parts.length - 1));
    }
}
