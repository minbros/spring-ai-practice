package com.example.aidemo.presentation;

import com.example.aidemo.application.ChatService;
import com.example.aidemo.domain.ChatReply;
import com.example.aidemo.domain.ChatRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.codec.ServerSentEvent;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequiredArgsConstructor
public class ChatController {

    private final ChatService chatService;

    @PostMapping("/api/chat")
    public Mono<ChatReply> chat(@Valid @RequestBody ChatRequest req) {
        return chatService.chat(req.message());
    }

    @GetMapping(value = "/api/chat/stream", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<ServerSentEvent<String>> stream(@RequestParam String message) {
        return chatService.stream(message);
    }
}
