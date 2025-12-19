package com.example.aidemo.domain;

import java.util.Map;

public record ChatReply(String content, Map<String, Object> metadata) {
}
