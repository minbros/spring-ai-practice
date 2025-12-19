package com.example.aidemo.domain;

import jakarta.validation.constraints.NotBlank;

public record ChatRequest(@NotBlank String message) {
}
