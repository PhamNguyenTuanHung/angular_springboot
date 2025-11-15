package com.angularspringbootecommerce.backend.services;

import com.angularspringbootecommerce.backend.dtos.request.AuthenticationRequest;
import com.angularspringbootecommerce.backend.dtos.request.UserCreationRequest;
import com.angularspringbootecommerce.backend.dtos.response.AuthenticationResponse;
import com.angularspringbootecommerce.backend.dtos.response.UserResponse;
import com.angularspringbootecommerce.backend.mappers.UserMapper;
import com.angularspringbootecommerce.backend.models.mysql.Role;
import com.angularspringbootecommerce.backend.models.mysql.User;
import com.angularspringbootecommerce.backend.models.mysql.UserRole;
import com.angularspringbootecommerce.backend.models.mysql.UserRoleId;
import com.angularspringbootecommerce.backend.repository.RoleRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.angularspringbootecommerce.backend.repository.UserRepository;
import com.angularspringbootecommerce.backend.repository.UserRoleRepository;

import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@Transactional
@RequiredArgsConstructor
public class AuthenticationService {

    private final UserRepository userRepository;
    private final UserRoleRepository userRoleRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final TokenService tokenService;
    private final UserMapper userMapper;


    public AuthenticationResponse register(UserCreationRequest req) {

        User user = userMapper.toUser(req);
        user.setPassword(passwordEncoder.encode(req.getPassword()));
        userRepository.save(user);

        Role role = roleRepository.findById("USER")
                .orElseThrow(() -> new RuntimeException("Role USER not found"));

        // 3. Tạo UserRole
        UserRole userRole = new UserRole();
        UserRoleId id = new UserRoleId();
        id.setUserId(user.getId());
        id.setRolesName(role.getName());
        userRole.setId(id);
        userRole.setUser(user);
        userRole.setRole(role);
        userRoleRepository.save(userRole);

        user.setUserRoles(Set.of(userRole));

        List<SimpleGrantedAuthority> authorities =
                user.getUserRoles().stream()
                        .map(ur -> new SimpleGrantedAuthority(ur.getRole().getName()))
                        .toList();

        Authentication authentication =
                new UsernamePasswordAuthenticationToken(user, null, authorities);


        // 6. Generate token
        String accessToken = tokenService.generateAccessToken(authentication);
        String refreshToken = tokenService.generateRefreshToken(authentication);

        return AuthenticationResponse.builder()
                .accessToken(accessToken)
                .refreshToken(refreshToken)
                .user(userMapper.toUserResponse(user))
                .build();
    }

    public AuthenticationResponse login(AuthenticationRequest authenticationRequest) {
        try {
            Authentication auth = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            authenticationRequest.getUsername(),
                            authenticationRequest.getPassword()
                    )
            );

            String accessToken = tokenService.generateAccessToken(auth);
            String refreshToken = tokenService.generateRefreshToken(auth);

            User user = (User) auth.getPrincipal();
            UserResponse userResponse = userMapper.toUserResponse(user);


            return AuthenticationResponse.builder()
                    .accessToken(accessToken)
                    .refreshToken(refreshToken)
                    .user(userResponse)
                    .build();

        } catch (UsernameNotFoundException ex) {
            throw new RuntimeException("Username không tồn tại");
        } catch (BadCredentialsException ex) {
            throw new RuntimeException("Password sai");
        } catch (Exception ex) {
            throw new RuntimeException("Đăng nhập thất bại: " + ex.getMessage());
        }
    }

    public AuthenticationResponse refreshToken(String refreshToken) {
        if (!tokenService.validateRefreshToken(refreshToken)) {
            throw new RuntimeException("Refresh token không hợp lệ");
        }

        String username = tokenService.extractUsername(refreshToken);
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User không tồn tại"));

        List<SimpleGrantedAuthority> authorities = user.getUserRoles().stream()
                .map(ur -> new SimpleGrantedAuthority(ur.getRole().getName()))
                .toList();

        Authentication authentication = new UsernamePasswordAuthenticationToken(
                user,
                null,
                authorities
        );

        String accessToken = tokenService.generateAccessToken(authentication);
        return AuthenticationResponse.builder()
                .accessToken(accessToken)
                .refreshToken(refreshToken)
                .user(userMapper.toUserResponse(user))
                .build();
    }


}
