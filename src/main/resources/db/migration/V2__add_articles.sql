CREATE TABLE articles (
    id UUID PRIMARY KEY,
    title VARCHAR(200) NOT NULL,
    slug VARCHAR(220) NOT NULL UNIQUE,
    excerpt VARCHAR(600) NOT NULL,
    content TEXT NOT NULL,
    cover_image_url VARCHAR(2048),
    status VARCHAR(20) NOT NULL DEFAULT 'DRAFT',
    published_at TIMESTAMP WITH TIME ZONE,
    created_at TIMESTAMP WITH TIME ZONE NOT NULL,
    updated_at TIMESTAMP WITH TIME ZONE NOT NULL,
    CONSTRAINT articles_status_check CHECK (status IN ('DRAFT', 'PUBLISHED'))
);

CREATE INDEX articles_public_idx ON articles (status, published_at DESC);
