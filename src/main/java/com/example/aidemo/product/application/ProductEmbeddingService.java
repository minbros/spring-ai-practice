package com.example.aidemo.product.application;

import com.example.aidemo.product.domain.Product;
import com.example.aidemo.product.infrastructure.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.embedding.EmbeddingModel;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.core.scheduler.Schedulers;

@Service
@RequiredArgsConstructor
public class ProductEmbeddingService {
    private final EmbeddingModel embeddingModel;
    private final ProductRepository productRepository;

    public Mono<Void> index(Product product) {
        return Mono.fromRunnable(() -> {
                    String text = String.format("%s %s",
                            product.getName(), product.getDescription());
                    float[] embeddingArray = embeddingModel.embed(text);
                    productRepository.updateEmbedding(product.getId(), embeddingArray);
                })
                .subscribeOn(Schedulers.boundedElastic()).then();
    }

    public Mono<Integer> indexAll() {
        return Mono.fromCallable(productRepository::findAll)
                .subscribeOn(Schedulers.boundedElastic())
                .flatMapMany(Flux::fromIterable)
                .flatMap(product -> index(product).thenReturn(1))
                .reduce(0, Integer::sum);
    }
}
