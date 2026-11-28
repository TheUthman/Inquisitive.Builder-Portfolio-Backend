package com.inquisitivebuilder.Portfolio.project;
import java.time.Instant; import java.util.UUID;
record ProjectResponse(UUID id,String title,String slug,String summary,String description,String challenge,String solution,String outcome,String imageUrl,String repositoryUrl,String liveUrl,ProjectStatus status,boolean featured,Instant publishedAt) { static ProjectResponse from(Project p) { return new ProjectResponse(p.id,p.title,p.slug,p.summary,p.description,p.challenge,p.solution,p.outcome,p.imageUrl,p.repositoryUrl,p.liveUrl,p.status,p.featured,p.publishedAt); } }
