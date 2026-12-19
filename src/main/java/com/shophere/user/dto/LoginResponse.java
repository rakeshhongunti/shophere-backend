package com.shophere.user.dto;

import com.shophere.user.entity.Role;

import java.util.List;

public record LoginResponse(
        String email,
        String message,
        List<String> roles
) {}
