package com.inquisitivebuilder.Portfolio.article;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

record ArticleRequest(
    @NotBlank @Size(max = 200) String title,
    @NotBlank @Pattern(regexp = "[a-z0-9]+(?:-[a-z0-9]+)*") @Size(max = 220) String slug,
    @NotBlank @Size(max = 600) String excerpt,
    @NotBlank @Size(max = 100_000) String content,
    @Size(max = 2048) String coverImageUrl
) { }
