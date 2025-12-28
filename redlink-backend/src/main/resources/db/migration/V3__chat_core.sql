CREATE TABLE IF NOT EXISTS conversation (
                                            id UUID PRIMARY KEY,
                                            type VARCHAR(20) NOT NULL,
    title VARCHAR(120),
    created_at TIMESTAMPTZ NOT NULL DEFAULT now()
    );

CREATE TABLE IF NOT EXISTS conversation_member (
                                                   id UUID PRIMARY KEY,
                                                   conversation_id UUID NOT NULL REFERENCES conversation(id) ON DELETE CASCADE,
    user_id UUID NOT NULL REFERENCES app_user(id) ON DELETE CASCADE,
    role VARCHAR(20) NOT NULL DEFAULT 'MEMBER',
    joined_at TIMESTAMPTZ NOT NULL DEFAULT now(),
    CONSTRAINT uq_conversation_member UNIQUE (conversation_id, user_id)
    );

CREATE INDEX IF NOT EXISTS idx_conv_member_conv ON conversation_member(conversation_id);

CREATE TABLE IF NOT EXISTS message (
                                       id UUID PRIMARY KEY,
                                       conversation_id UUID NOT NULL REFERENCES conversation(id) ON DELETE CASCADE,
    sender_id UUID NOT NULL REFERENCES app_user(id) ON DELETE CASCADE,
    content TEXT NOT NULL,
    status VARCHAR(20) NOT NULL DEFAULT 'SENT',
    created_at TIMESTAMPTZ NOT NULL DEFAULT now()
    );

CREATE INDEX IF NOT EXISTS idx_message_conv_created ON message(conversation_id, created_at);
