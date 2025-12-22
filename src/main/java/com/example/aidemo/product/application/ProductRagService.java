package com.example.aidemo.product.application;

import com.example.aidemo.product.domain.ProductAnswer;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.chat.model.Generation;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;
import reactor.core.scheduler.Schedulers;

import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProductRagService {
    private static final String SEARCH_TEMPLATE = """
            너는 상품 추천 도우미야. 아래 검색 결과만 근거로 간결하게 답변해.
            검색 결과:
            {context}
            
            사용자 질문: {question}
            """;

    private final ProductSearchService productSearchService;
    private final ChatClient chatClient;

    public Mono<ProductAnswer> answer(String question, int topK) {
        return productSearchService.search(question, topK)
                .flatMap(contexts -> {
                    String contextText = contexts.stream()
                            .map(c -> "- %s | %s | 가격:%s | 재고:%d".formatted(
                                    c.name(), c.description(), c.price(), c.stock()))
                            .collect(Collectors.joining("\n"));

                    if (contextText.isBlank()) {
                        return Mono.just(new ProductAnswer("검색 결과가 없어 답변을 만들 수 없습니다.", contexts));
                    }

                    Prompt prompt = new PromptTemplate(SEARCH_TEMPLATE).create(Map.of(
                            "context", contextText,
                            "question", question));

                    return Mono.fromCallable(() -> {
                                ChatResponse response = chatClient.prompt(prompt).call().chatResponse();
                                Generation generation = Objects.requireNonNull(response).getResult();
                                return new ProductAnswer(generation.getOutput().getText(), contexts);
                            })
                            .subscribeOn(Schedulers.boundedElastic());
                });
    }
}
