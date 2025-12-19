package com.example.aidemo.dto;

import java.util.Map;

public record ChatReply(String content, Map<String, Object> metadata) {
}
