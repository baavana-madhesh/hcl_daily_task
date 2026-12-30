package com.example.assignment9.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record DemoRequest(
        @NotBlank(message = "name is required")
        @Size(max = 60, message = "name must be at most 60 characters")
        String name) { }
