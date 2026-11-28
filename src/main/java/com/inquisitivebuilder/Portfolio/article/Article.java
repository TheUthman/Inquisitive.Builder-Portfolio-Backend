package com.inquisitivebuilder.Portfolio.article;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "articles")
class Article {
    @Id
    UUID id = UUID.randomUUID();
    String title;
    @Column(unique = true)
    String slug;
    String excerpt;
    @Column(columnDefinition = "TEXT")
    String content;
    String coverImageUrl;
    @Enumerated(EnumType.STRING)
    ArticleStatus status = ArticleStatus.DRAFT;
    Instant publishedAt;
    Instant createdAt = Instant.now();
    Instant updatedAt = Instant.now();

    protected Article() { }

    Article(ArticleRequest request) {
        update(request);
    }

    void update(ArticleRequest request) {
        title = request.title();
        slug = request.slug();
        excerpt = request.excerpt();
        content = request.content();
        coverImageUrl = request.coverImageUrl();
        updatedAt = Instant.now();
    }

    void publish() {
        status = ArticleStatus.PUBLISHED;
        if (publishedAt == null) {
            publishedAt = Instant.now();
        }
        updatedAt = Instant.now();
    }
}
