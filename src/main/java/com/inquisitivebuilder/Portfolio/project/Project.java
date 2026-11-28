package com.inquisitivebuilder.Portfolio.project;
import java.time.Instant;
import java.util.UUID;
import jakarta.persistence.*;

@Entity @Table(name="projects")
class Project {
 @Id UUID id=UUID.randomUUID();
 String title;
 @Column(unique=true) String slug;
 String summary;
 @Column(columnDefinition="TEXT") String description;
 @Column(columnDefinition="TEXT") String challenge;
 @Column(columnDefinition="TEXT") String solution;
 @Column(columnDefinition="TEXT") String outcome;
 String imageUrl; String repositoryUrl; String liveUrl;
 @Enumerated(EnumType.STRING) ProjectStatus status=ProjectStatus.DRAFT;
 boolean featured; Instant publishedAt; Instant createdAt=Instant.now();
 Instant updatedAt=Instant.now();
 protected Project() {} Project(ProjectRequest r) { update(r); }
 void update(ProjectRequest r) { title=r.title(); slug=r.slug(); summary=r.summary(); description=r.description(); challenge=r.challenge(); solution=r.solution(); outcome=r.outcome(); imageUrl=r.imageUrl(); repositoryUrl=r.repositoryUrl(); liveUrl=r.liveUrl(); status=r.status(); featured=r.featured(); publishedAt=status==ProjectStatus.PUBLISHED ? (publishedAt==null?Instant.now():publishedAt) : null; updatedAt=Instant.now(); }
}
