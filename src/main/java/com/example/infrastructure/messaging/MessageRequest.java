package com.example.infrastructure.messaging;

import jakarta.validation.constraints.NotBlank;

public record MessageRequest(@NotBlank String message) {
}
