package com.inquisitivebuilder.Portfolio.project;
import jakarta.validation.constraints.*;
import java.util.List;
import java.util.UUID;
record ProjectRequest(@NotBlank @Size(max=160) String title, @NotBlank @Pattern(regexp="[a-z0-9]+(?:-[a-z0-9]+)*") @Size(max=180) String slug, @NotBlank @Size(max=100) String category, @NotBlank @Size(max=500) String summary, String description, String challenge, String solution, String outcome, @Size(max=2048) String imageUrl, @Size(max=2048) String repositoryUrl, @Size(max=2048) String liveUrl, List<UUID> technologyIds, @NotNull ProjectStatus status, boolean featured) {}
