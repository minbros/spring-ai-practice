package com.example.aidemo.product.domain;

import java.util.List;

public record ProductAnswer(
        String answer,
        List<ProductSearchResult> contexts
) {
}
