package com.inquisitivebuilder.Portfolio.project;
import java.time.Instant;
import java.util.*;
import com.inquisitivebuilder.Portfolio.technology.Technology;
import jakarta.persistence.*;

@Entity @Table(name="projects")
class Project {
 @Id UUID id=UUID.randomUUID();
 String title;
 @Column(unique=true) String slug;
 String category;
 String summary;
 @Column(columnDefinition="TEXT") String description;
 @Column(columnDefinition="TEXT") String challenge;
 @Column(columnDefinition="TEXT") String solution;
 @Column(columnDefinition="TEXT") String outcome;
 String imageUrl; String repositoryUrl; String liveUrl;
 @ManyToMany(fetch=FetchType.EAGER) @JoinTable(name="project_technologies", joinColumns=@JoinColumn(name="project_id"), inverseJoinColumns=@JoinColumn(name="technology_id")) Set<Technology> technologies=new LinkedHashSet<>();
 @Enumerated(EnumType.STRING) ProjectStatus status=ProjectStatus.DRAFT;
 boolean featured; Instant publishedAt; Instant createdAt=Instant.now();
 Instant updatedAt=Instant.now();
 protected Project() {} Project(ProjectRequest r, Set<Technology> technologies) { update(r, technologies); }
 void update(ProjectRequest r, Set<Technology> technologies) { title=r.title(); slug=r.slug(); category=r.category().trim(); summary=r.summary(); description=r.description(); challenge=r.challenge(); solution=r.solution(); outcome=r.outcome(); imageUrl=r.imageUrl(); repositoryUrl=r.repositoryUrl(); liveUrl=r.liveUrl(); this.technologies=new LinkedHashSet<>(technologies); status=r.status(); featured=r.featured(); publishedAt=status==ProjectStatus.PUBLISHED ? (publishedAt==null?Instant.now():publishedAt) : null; updatedAt=Instant.now(); }
}
