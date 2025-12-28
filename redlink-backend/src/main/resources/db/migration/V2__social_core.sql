-- USER PROFILE (1-1 con app_user)
CREATE TABLE IF NOT EXISTS user_profile (
                                            id UUID PRIMARY KEY,
                                            user_id UUID NOT NULL UNIQUE REFERENCES app_user(id) ON DELETE CASCADE,
    display_name VARCHAR(80),
    bio VARCHAR(280),
    avatar_url TEXT,
    website VARCHAR(255),
    location VARCHAR(120),
    created_at TIMESTAMPTZ NOT NULL DEFAULT now(),
    updated_at TIMESTAMPTZ NOT NULL DEFAULT now()
    );

-- POST
CREATE TABLE IF NOT EXISTS post (
                                    id UUID PRIMARY KEY,
                                    author_id UUID NOT NULL REFERENCES app_user(id),
    content TEXT NOT NULL,
    visibility VARCHAR(20) NOT NULL DEFAULT 'PUBLIC',
    status VARCHAR(20) NOT NULL DEFAULT 'ACTIVE',
    created_at TIMESTAMPTZ NOT NULL DEFAULT now(),
    updated_at TIMESTAMPTZ NOT NULL DEFAULT now()
    );

CREATE INDEX IF NOT EXISTS idx_post_author_id ON post(author_id);
CREATE INDEX IF NOT EXISTS idx_post_created_at ON post(created_at);

-- LIKE (evitar like duplicado)
CREATE TABLE IF NOT EXISTS post_like (
                                         id UUID PRIMARY KEY,
                                         user_id UUID NOT NULL REFERENCES app_user(id) ON DELETE CASCADE,
    post_id UUID NOT NULL REFERENCES post(id) ON DELETE CASCADE,
    created_at TIMESTAMPTZ NOT NULL DEFAULT now(),
    CONSTRAINT uq_post_like UNIQUE (user_id, post_id)
    );

CREATE INDEX IF NOT EXISTS idx_post_like_post_id ON post_like(post_id);

-- COMMENT (thread con parent_comment_id)
CREATE TABLE IF NOT EXISTS comment (
                                       id UUID PRIMARY KEY,
                                       post_id UUID NOT NULL REFERENCES post(id) ON DELETE CASCADE,
    author_id UUID NOT NULL REFERENCES app_user(id) ON DELETE CASCADE,
    parent_comment_id UUID NULL REFERENCES comment(id) ON DELETE CASCADE,
    content TEXT NOT NULL,
    status VARCHAR(20) NOT NULL DEFAULT 'ACTIVE',
    created_at TIMESTAMPTZ NOT NULL DEFAULT now(),
    updated_at TIMESTAMPTZ NOT NULL DEFAULT now()
    );

CREATE INDEX IF NOT EXISTS idx_comment_post_id ON comment(post_id);
CREATE INDEX IF NOT EXISTS idx_comment_parent_id ON comment(parent_comment_id);
