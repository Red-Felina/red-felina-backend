package com.redfelina.red_felina_backend.mapper;

import com.redfelina.red_felina_backend.dto.UserResponse;
import com.redfelina.red_felina_backend.entity.User;

public class UserMapper {
    public static UserResponse toResponse(User user) {
        return new UserResponse(
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.getRole().getName()
        );
    }
}