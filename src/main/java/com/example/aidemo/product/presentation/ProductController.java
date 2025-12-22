package com.example.aidemo.product.presentation;

import com.example.aidemo.product.application.ProductEmbeddingService;
import com.example.aidemo.product.application.ProductRagService;
import com.example.aidemo.product.application.ProductSearchService;
import com.example.aidemo.product.domain.ProductAnswer;
import com.example.aidemo.product.domain.ProductSearchResult;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {
    private final ProductEmbeddingService productEmbeddingService;
    private final ProductSearchService productSearchService;
    private final ProductRagService productRagService;

    @PostMapping("/reindex")
    public Mono<ProductReindexResponse> reindexAll() {
        return productEmbeddingService.indexAll()
                .map(ProductReindexResponse::new);
    }

    @GetMapping("/search")
    public Mono<List<ProductSearchResult>> search(
            @RequestParam("q") String query,
            @RequestParam(value = "topK", defaultValue = "5") int topK
    ) {
        return productSearchService.search(query, topK);
    }

    @GetMapping("/ask")
    public Mono<ProductAnswer> ask(
            @RequestParam("q") String query,
            @RequestParam(value = "topK", defaultValue = "5") int topK
    ) {
        return productRagService.answer(query, topK);
    }
}
