package com.redlink.model.commerce;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

public class Order {

    private final UUID id;
    private final UUID buyerId;

    private OrderStatus status;
    private final List<OrderItem> items;

    private final Instant createdAt;
    private Instant updatedAt;

    public Order(UUID id, UUID buyerId, OrderStatus status, List<OrderItem> items, Instant createdAt, Instant updatedAt) {
        this.id = Objects.requireNonNull(id, "id");
        this.buyerId = Objects.requireNonNull(buyerId, "buyerId");
        this.status = Objects.requireNonNull(status, "status");
        this.items = new ArrayList<>(Objects.requireNonNull(items, "items"));
        this.createdAt = Objects.requireNonNull(createdAt, "createdAt");
        this.updatedAt = Objects.requireNonNull(updatedAt, "updatedAt");
    }

    public static Order create(UUID buyerId) {
        Instant now = Instant.now();
        return new Order(UUID.randomUUID(), buyerId, OrderStatus.CREATED, List.of(), now, now);
    }

    public void addItem(OrderItem item) {
        this.items.add(Objects.requireNonNull(item, "item"));
        touch();
    }

    public void markPaid() { this.status = OrderStatus.PAID; touch(); }
    public void cancel() { this.status = OrderStatus.CANCELLED; touch(); }

    public BigDecimal total() {
        return items.stream()
                .map(i -> i.getUnitPrice().multiply(BigDecimal.valueOf(i.getQuantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    private void touch() { this.updatedAt = Instant.now(); }

    public UUID getId() { return id; }
    public UUID getBuyerId() { return buyerId; }
    public OrderStatus getStatus() { return status; }
    public List<OrderItem> getItems() { return List.copyOf(items); }
    public Instant getCreatedAt() { return createdAt; }
    public Instant getUpdatedAt() { return updatedAt; }
}
