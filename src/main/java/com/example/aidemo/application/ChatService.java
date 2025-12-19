package com.example.aidemo.application;

import com.example.aidemo.domain.ChatModel;
import com.example.aidemo.domain.ChatReply;
import com.example.aidemo.domain.ChatRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.codec.ServerSentEvent;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class ChatService {
    private final ChatModel chatModel;

    public Mono<ChatReply> chat(String message) {
        return chatModel.chat(new ChatRequest(message));
    }

    public Flux<ServerSentEvent<String>> stream(String message) {
        return chatModel.stream(new ChatRequest(message));
    }
}
