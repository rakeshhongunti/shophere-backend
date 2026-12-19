package com.shophere.user.service;

import com.shophere.user.dto.LoginRequest;
import com.shophere.user.dto.LoginResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final AuthenticationManager manager;

    public LoginResponse login(LoginRequest request) {

        String email = request.email().trim().toLowerCase();

        Authentication authentication =
                manager.authenticate(
                        UsernamePasswordAuthenticationToken.unauthenticated(
                                email,
                                request.password()));

        List<String> roles = authentication.getAuthorities()
                .stream()
                .map(authority -> authority.getAuthority())
                .filter(authority -> authority.startsWith("ROLE_"))
                .toList();

        return new LoginResponse(
                authentication.getName(),
                "Login successful",
                roles
        );
    }
}
