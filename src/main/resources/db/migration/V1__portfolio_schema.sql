CREATE TABLE profiles (
    id UUID PRIMARY KEY,
    display_name VARCHAR(120) NOT NULL,
    headline VARCHAR(180) NOT NULL,
    short_bio VARCHAR(500) NOT NULL,
    biography TEXT,
    location VARCHAR(120),
    avatar_url VARCHAR(2048),
    availability VARCHAR(180),
    social_links JSONB,
    updated_at TIMESTAMP WITH TIME ZONE NOT NULL
);

CREATE TABLE projects (
    id UUID PRIMARY KEY,
    title VARCHAR(160) NOT NULL,
    slug VARCHAR(180) NOT NULL UNIQUE,
    summary VARCHAR(500) NOT NULL,
    description TEXT,
    challenge TEXT,
    solution TEXT,
    outcome TEXT,
    repository_url VARCHAR(2048),
    live_url VARCHAR(2048),
    status VARCHAR(20) NOT NULL,
    featured BOOLEAN NOT NULL DEFAULT FALSE,
    published_at TIMESTAMP WITH TIME ZONE,
    created_at TIMESTAMP WITH TIME ZONE NOT NULL,
    updated_at TIMESTAMP WITH TIME ZONE NOT NULL,
    CONSTRAINT projects_status_check CHECK (status IN ('DRAFT', 'PUBLISHED', 'ARCHIVED'))
);
CREATE INDEX projects_public_idx ON projects (status, published_at DESC);

CREATE TABLE technologies (
    id UUID PRIMARY KEY,
    name VARCHAR(100) NOT NULL UNIQUE,
    category VARCHAR(100) NOT NULL,
    icon_name VARCHAR(120),
    description VARCHAR(500),
    sort_order INTEGER NOT NULL DEFAULT 0
);

CREATE TABLE messages (
    id UUID PRIMARY KEY,
    sender_name VARCHAR(120) NOT NULL,
    sender_email VARCHAR(254) NOT NULL,
    subject VARCHAR(200) NOT NULL,
    body TEXT NOT NULL,
    status VARCHAR(20) NOT NULL DEFAULT 'NEW',
    submitted_at TIMESTAMP WITH TIME ZONE NOT NULL,
    read_at TIMESTAMP WITH TIME ZONE,
    CONSTRAINT messages_status_check CHECK (status IN ('NEW', 'READ', 'ARCHIVED'))
);
CREATE INDEX messages_status_idx ON messages (status, submitted_at DESC);
