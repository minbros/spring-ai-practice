package com.example.aidemo.chat.domain;

import org.springframework.http.codec.ServerSentEvent;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface ChatModel {
    Mono<ChatReply> chat(ChatRequest request);

    Flux<ServerSentEvent<String>> stream(ChatRequest request);
}
