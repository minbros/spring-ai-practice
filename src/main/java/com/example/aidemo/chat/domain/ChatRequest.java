package com.example.aidemo.chat.domain;

import jakarta.validation.constraints.NotBlank;

public record ChatRequest(@NotBlank String message) {
}
