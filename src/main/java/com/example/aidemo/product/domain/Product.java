package com.example.aidemo.product.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.ColumnDefault;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.UUID;

@Getter
@Entity
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Table(name = "product")
public class Product {
    @Id
    @Column(name = "id", nullable = false)
    private UUID id;

    @Column(name = "seller_id", nullable = false)
    private UUID sellerId;

    @Column(name = "name", nullable = false, length = 100)
    private String name;

    @Column(name = "description", length = Integer.MAX_VALUE)
    private String description;

    @Column(name = "price", nullable = false, precision = 15, scale = 2)
    private BigDecimal price;

    @ColumnDefault("0")
    @Column(name = "stock", nullable = false)
    private Integer stock;

    @ColumnDefault("'ACTIVE'")
    @Column(name = "status", nullable = false, length = 20)
    private String status;

    @ColumnDefault("'00000000-0000-0000-0000-000000000000'")
    @Column(name = "reg_id", nullable = false)
    private UUID regId;

    @ColumnDefault("now()")
    @Column(name = "reg_dt", nullable = false)
    private OffsetDateTime regDt;

    @ColumnDefault("'00000000-0000-0000-0000-000000000000'")
    @Column(name = "modify_id", nullable = false)
    private UUID modifyId;

    @ColumnDefault("now()")
    @Column(name = "modify_dt", nullable = false)
    private OffsetDateTime modifyDt;

    @Column(name = "embedding", columnDefinition = "vector(1536)")
    private Object embedding;
}
