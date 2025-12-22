package com.example.aidemo.product.application;

import com.example.aidemo.product.domain.ProductSearchResult;
import com.example.aidemo.product.infrastructure.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.embedding.EmbeddingModel;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;
import reactor.core.scheduler.Schedulers;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductSearchService {
    private final EmbeddingModel embeddingModel;
    private final ProductRepository productRepository;

    public Mono<List<ProductSearchResult>> search(String query, int topK) {
        return Mono.fromCallable(() -> embeddingModel.embed(query))
                .subscribeOn(Schedulers.boundedElastic())
                .map(vector -> productRepository.searchSimilar(vector, topK));
    }
}
