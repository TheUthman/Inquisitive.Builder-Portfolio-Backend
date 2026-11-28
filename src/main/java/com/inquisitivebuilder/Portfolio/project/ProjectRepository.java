package com.inquisitivebuilder.Portfolio.project;
import java.util.*;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.repository.JpaRepository;
interface ProjectRepository extends JpaRepository<Project, UUID> { Page<Project> findByStatus(ProjectStatus status, Pageable pageable); Optional<Project> findBySlugAndStatus(String slug, ProjectStatus status); boolean existsBySlug(String slug); boolean existsBySlugAndIdNot(String slug, UUID id); }
