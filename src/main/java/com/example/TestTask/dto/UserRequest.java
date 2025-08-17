package com.example.TestTask.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public record UserRequest(
        @NotBlank String fio,
        @Pattern(regexp = "\\+\\d{10,15}") String phoneNumber,
        @NotBlank String avatar,
        @NotBlank String roleName
) {}
