package com.example.TestTask.dto;

import java.util.UUID;

public record UserResponse(
        UUID id,
        String fio,
        String phoneNumber,
        String avatar,
        String roleName
) {}
