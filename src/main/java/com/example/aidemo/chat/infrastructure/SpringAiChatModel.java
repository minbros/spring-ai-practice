package com.example.aidemo.chat.infrastructure;

import com.example.aidemo.chat.domain.ChatModel;
import com.example.aidemo.chat.domain.ChatReply;
import com.example.aidemo.chat.domain.ChatRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.chat.model.Generation;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.http.codec.ServerSentEvent;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.core.scheduler.Schedulers;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

@Component
@RequiredArgsConstructor
public class SpringAiChatModel implements ChatModel {

    private final ChatClient chatClient;
    private final PromptTemplate shoppingAssistantTemplate;

    public Mono<ChatReply> chat(ChatRequest request) {
        return Mono.fromCallable(() -> {
                    Prompt prompt = shoppingAssistantTemplate.create(Map.of("question", request.message()));
                    ChatResponse response = chatClient.prompt(prompt).call().chatResponse();
                    Generation generation = Objects.requireNonNull(response).getResult();

                    Map<String, Object> metadata = new HashMap<>();
                    response.getMetadata().entrySet()
                            .forEach(entry -> metadata.put(entry.getKey(), entry.getValue()));
                    return new ChatReply(generation.getOutput().getText(), metadata);
                })
                .subscribeOn(Schedulers.boundedElastic());
    }

    public Flux<ServerSentEvent<String>> stream(ChatRequest request) {
        Prompt prompt = shoppingAssistantTemplate.create(Map.of("question", request.message()));
        return chatClient.prompt(prompt)
                .stream()
                .content()
                .map(token -> ServerSentEvent.builder(token).build());
    }
}
