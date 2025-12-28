package com.redlink.model.commerce;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.Objects;
import java.util.UUID;

public class Product {

    private final UUID id;
    private final UUID sellerId;

    private String title;
    private String description;
    private BigDecimal price;
    private int stock;
    private ProductStatus status;

    private final Instant createdAt;
    private Instant updatedAt;

    public Product(UUID id,
                   UUID sellerId,
                   String title,
                   String description,
                   BigDecimal price,
                   int stock,
                   ProductStatus status,
                   Instant createdAt,
                   Instant updatedAt) {

        this.id = Objects.requireNonNull(id, "id");
        this.sellerId = Objects.requireNonNull(sellerId, "sellerId");
        this.title = Objects.requireNonNull(title, "title");
        this.description = description;
        this.price = Objects.requireNonNull(price, "price");
        this.stock = stock;
        this.status = Objects.requireNonNull(status, "status");
        this.createdAt = Objects.requireNonNull(createdAt, "createdAt");
        this.updatedAt = Objects.requireNonNull(updatedAt, "updatedAt");
    }

    public static Product create(UUID sellerId, String title, String description, BigDecimal price, int stock) {
        Instant now = Instant.now();
        return new Product(
                UUID.randomUUID(),
                sellerId,
                title,
                description,
                price,
                stock,
                ProductStatus.ACTIVE,
                now,
                now
        );
    }

    public void update(String title, String description, BigDecimal price, int stock) {
        this.title = Objects.requireNonNull(title, "title");
        this.description = description;
        this.price = Objects.requireNonNull(price, "price");
        this.stock = stock;
        this.updatedAt = Instant.now();
    }

    public void pause() { this.status = ProductStatus.PAUSED; this.updatedAt = Instant.now(); }
    public void activate() { this.status = ProductStatus.ACTIVE; this.updatedAt = Instant.now(); }

    public UUID getId() { return id; }
    public UUID getSellerId() { return sellerId; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public BigDecimal getPrice() { return price; }
    public int getStock() { return stock; }
    public ProductStatus getStatus() { return status; }
    public Instant getCreatedAt() { return createdAt; }
    public Instant getUpdatedAt() { return updatedAt; }
}
