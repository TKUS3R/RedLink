package com.redlink.model.commerce;

import java.math.BigDecimal;
import java.util.Objects;
import java.util.UUID;

public class OrderItem {

    private final UUID id;
    private final UUID productId;
    private int quantity;
    private BigDecimal unitPrice;

    public OrderItem(UUID id, UUID productId, int quantity, BigDecimal unitPrice) {
        this.id = Objects.requireNonNull(id, "id");
        this.productId = Objects.requireNonNull(productId, "productId");
        this.quantity = quantity;
        this.unitPrice = Objects.requireNonNull(unitPrice, "unitPrice");
    }

    public static OrderItem create(UUID productId, int quantity, BigDecimal unitPrice) {
        return new OrderItem(UUID.randomUUID(), productId, quantity, unitPrice);
    }

    public UUID getId() { return id; }
    public UUID getProductId() { return productId; }
    public int getQuantity() { return quantity; }
    public BigDecimal getUnitPrice() { return unitPrice; }
}
