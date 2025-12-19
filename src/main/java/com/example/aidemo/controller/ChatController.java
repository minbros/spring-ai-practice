package com.example.aidemo.controller;

import com.example.aidemo.dto.ChatRequest;
import com.example.aidemo.dto.ChatReply;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.chat.model.Generation;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;
import reactor.core.scheduler.Schedulers;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

@RestController
@RequiredArgsConstructor
public class ChatController {

    private final ChatClient chatClient;

    @PostMapping("/api/chat")
    public Mono<ChatReply> chat(@Valid @RequestBody ChatRequest req) {
        return Mono.fromCallable(() -> {
                    ChatResponse chatResponse = chatClient.prompt()
                            .system("너는 쇼핑 도우미야. 간결히 답해.")
                            .user(req.message())
                            .call()
                            .chatResponse();

                    Generation result = Objects.requireNonNull(chatResponse).getResult();
                    Map<String, Object> metadata = new HashMap<>();
                    metadata.put("finishReason", result.getMetadata().getFinishReason());

                    return new ChatReply(result.getOutput().getText(), metadata);
                })
                .subscribeOn(Schedulers.boundedElastic());
    }
}
