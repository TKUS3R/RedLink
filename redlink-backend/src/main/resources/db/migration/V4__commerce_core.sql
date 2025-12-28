CREATE TABLE IF NOT EXISTS product (
                                       id UUID PRIMARY KEY,
                                       seller_id UUID NOT NULL REFERENCES app_user(id) ON DELETE CASCADE,
    title VARCHAR(120) NOT NULL,
    description TEXT,
    price NUMERIC(12,2) NOT NULL,
    stock INT NOT NULL DEFAULT 0,
    status VARCHAR(20) NOT NULL DEFAULT 'ACTIVE',
    created_at TIMESTAMPTZ NOT NULL DEFAULT now(),
    updated_at TIMESTAMPTZ NOT NULL DEFAULT now()
    );

CREATE INDEX IF NOT EXISTS idx_product_seller ON product(seller_id);

CREATE TABLE IF NOT EXISTS "order" (
                                       id UUID PRIMARY KEY,
                                       buyer_id UUID NOT NULL REFERENCES app_user(id) ON DELETE CASCADE,
    status VARCHAR(20) NOT NULL DEFAULT 'CREATED',
    created_at TIMESTAMPTZ NOT NULL DEFAULT now(),
    updated_at TIMESTAMPTZ NOT NULL DEFAULT now()
    );

CREATE INDEX IF NOT EXISTS idx_order_buyer ON "order"(buyer_id);

CREATE TABLE IF NOT EXISTS order_item (
                                          id UUID PRIMARY KEY,
                                          order_id UUID NOT NULL REFERENCES "order"(id) ON DELETE CASCADE,
    product_id UUID NOT NULL REFERENCES product(id),
    quantity INT NOT NULL,
    unit_price NUMERIC(12,2) NOT NULL
    );

CREATE INDEX IF NOT EXISTS idx_order_item_order ON order_item(order_id);
