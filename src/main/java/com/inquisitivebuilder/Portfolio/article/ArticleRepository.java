package com.inquisitivebuilder.Portfolio.article;

import java.util.Optional;
import java.util.UUID;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

interface ArticleRepository extends JpaRepository<Article, UUID> {
    Page<Article> findByStatus(ArticleStatus status, Pageable pageable);
    Optional<Article> findBySlugAndStatus(String slug, ArticleStatus status);
    boolean existsBySlug(String slug);
    boolean existsBySlugAndIdNot(String slug, UUID id);
}
