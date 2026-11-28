package com.inquisitivebuilder.Portfolio.article;

import com.inquisitivebuilder.Portfolio.common.ConflictException;
import com.inquisitivebuilder.Portfolio.security.AdminAuthorization;
import jakarta.validation.Valid;
import java.util.UUID;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1")
class ArticleController {
    private final ArticleRepository articles;
    private final AdminAuthorization admin;

    ArticleController(ArticleRepository articles, AdminAuthorization admin) {
        this.articles = articles;
        this.admin = admin;
    }

    @GetMapping("/articles")
    Page<ArticleResponse> listPublished(
        @PageableDefault(size = 12, sort = "publishedAt", direction = Sort.Direction.DESC) Pageable pageable) {
        return articles.findByStatus(ArticleStatus.PUBLISHED, pageable).map(ArticleResponse::from);
    }

    @GetMapping("/articles/{slug}")
    ArticleResponse getPublished(@PathVariable String slug) {
        return articles.findBySlugAndStatus(slug, ArticleStatus.PUBLISHED)
            .map(ArticleResponse::from)
            .orElseThrow(() -> new IllegalArgumentException("Article not found"));
    }

    @PostMapping("/admin/articles")
    ResponseEntity<ArticleResponse> create(@AuthenticationPrincipal Jwt jwt, @Valid @RequestBody ArticleRequest request) {
        admin.requireAdmin(jwt);
        if (articles.existsBySlug(request.slug())) {
            throw new ConflictException("Slug already exists");
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(ArticleResponse.from(articles.save(new Article(request))));
    }

    @PutMapping("/admin/articles/{id}")
    ArticleResponse update(@AuthenticationPrincipal Jwt jwt, @PathVariable UUID id, @Valid @RequestBody ArticleRequest request) {
        admin.requireAdmin(jwt);
        var article = articles.findById(id).orElseThrow(() -> new IllegalArgumentException("Article not found"));
        if (articles.existsBySlugAndIdNot(request.slug(), id)) {
            throw new ConflictException("Slug already exists");
        }
        article.update(request);
        return ArticleResponse.from(articles.save(article));
    }

    @PatchMapping("/admin/articles/{id}/publish")
    ArticleResponse publish(@AuthenticationPrincipal Jwt jwt, @PathVariable UUID id) {
        admin.requireAdmin(jwt);
        var article = articles.findById(id).orElseThrow(() -> new IllegalArgumentException("Article not found"));
        article.publish();
        return ArticleResponse.from(articles.save(article));
    }

    @DeleteMapping("/admin/articles/{id}")
    ResponseEntity<Void> delete(@AuthenticationPrincipal Jwt jwt, @PathVariable UUID id) {
        admin.requireAdmin(jwt);
        if (!articles.existsById(id)) {
            throw new IllegalArgumentException("Article not found");
        }
        articles.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
