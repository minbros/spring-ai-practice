package com.example.aidemo.product.infrastructure;

import com.example.aidemo.product.domain.Product;
import com.example.aidemo.product.domain.ProductSearchResult;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

public interface ProductRepository extends JpaRepository<Product, UUID> {
    @Modifying
    @Transactional
    @Query(value = "UPDATE product SET embedding = :vector WHERE id = :id", nativeQuery = true)
    void updateEmbedding(UUID id, float[] vector);

    @Query(value = """
            SELECT id,
                   name,
                   description,
                   price,
                   stock,
                   status,
                   embedding <=> CAST(:vector AS vector) AS score
              FROM product
             WHERE status = 'ACTIVE'
               AND stock > 0
             ORDER BY embedding <=> CAST(:vector AS vector)
             LIMIT :topK
            """, nativeQuery = true)
    List<ProductSearchResult> searchSimilar(@Param("vector") float[] vector,
                                            @Param("topK") int topK);
}
