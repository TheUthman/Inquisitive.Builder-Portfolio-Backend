package com.inquisitivebuilder.Portfolio.article;

import java.time.Instant;
import java.util.UUID;

record ArticleResponse(
    UUID id,
    String title,
    String slug,
    String excerpt,
    String content,
    String coverImageUrl,
    ArticleStatus status,
    Instant publishedAt,
    Instant createdAt,
    Instant updatedAt
) {
    static ArticleResponse from(Article article) {
        return new ArticleResponse(article.id, article.title, article.slug, article.excerpt,
            article.content, article.coverImageUrl, article.status, article.publishedAt,
            article.createdAt, article.updatedAt);
    }
}
