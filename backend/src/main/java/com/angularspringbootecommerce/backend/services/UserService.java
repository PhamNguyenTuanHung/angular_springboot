package com.angularspringbootecommerce.backend.services;

import com.angularspringbootecommerce.backend.dtos.request.UserUpdateRequest;
import com.angularspringbootecommerce.backend.dtos.response.UserResponse;
import com.angularspringbootecommerce.backend.exceptions.AppException;
import com.angularspringbootecommerce.backend.mappers.UserMapper;
import com.angularspringbootecommerce.backend.models.mysql.User;
import com.angularspringbootecommerce.backend.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;


@Service
@RequiredArgsConstructor
public class UserService implements UserDetailsService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final UserMapper userMapper;

    public List<UserResponse> getAllUsers() {
        return userRepository.findAll()
                .stream()
                .map(userMapper::toUserResponse)
                .toList();
    }

    public UserResponse getUserById(String id, Authentication authentication) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new AppException("Không tìm đc.", HttpStatus.BAD_REQUEST));
        Set<String> roles = user.getUserRoles()
                .stream()
                .map(ur -> ur.getRole().getName())
                .collect(Collectors.toSet());
        UserResponse userResponse = userMapper.toUserResponse(user);
        userResponse.setRoles(roles);
        if (!user.getUsername().equals(authentication.getName())) {
            throw new AppException("Access denied.", HttpStatus.BAD_REQUEST);
        }
        return userResponse;
    }

    public UserResponse updateUserById(String id, UserUpdateRequest userUpdateRequest, Authentication authentication) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new AppException("User not found", HttpStatus.BAD_REQUEST));
        if (!user.getUsername().equals(authentication.getName())) {
            throw new AppException("Access denied", HttpStatus.BAD_REQUEST);
        }
        String newName = userUpdateRequest.getName();
        if (newName != null && !newName.isEmpty()) {

            user.setFirstName(newName);
        }
        LocalDate newDOB = userUpdateRequest.getDob();

        if (newDOB != null) {
            user.setDob(newDOB);
        }
        userRepository.save(user);
        return userMapper.toUserResponse(user);
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("Không tìm thấy user: " + username));
    }

}
