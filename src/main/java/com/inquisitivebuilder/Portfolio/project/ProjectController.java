package com.inquisitivebuilder.Portfolio.project;
import com.inquisitivebuilder.Portfolio.security.AdminAuthorization; import com.inquisitivebuilder.Portfolio.common.ConflictException; import com.inquisitivebuilder.Portfolio.technology.*;
import jakarta.validation.Valid; import java.util.*;
import org.springframework.data.domain.*; import org.springframework.data.web.PageableDefault; import org.springframework.http.*; import org.springframework.security.core.annotation.AuthenticationPrincipal; import org.springframework.security.oauth2.jwt.Jwt; import org.springframework.web.bind.annotation.*;

@RestController @RequestMapping("/api/v1")
class ProjectController {
 private final ProjectRepository projects; private final TechnologyRepository technologies; private final AdminAuthorization admin;
 ProjectController(ProjectRepository projects, TechnologyRepository technologies, AdminAuthorization admin){this.projects=projects;this.technologies=technologies;this.admin=admin;}
 @GetMapping("/projects") Page<ProjectResponse> list(@RequestParam(required=false) String category,@RequestParam(required=false) UUID technologyId,@PageableDefault(size=12,sort="publishedAt",direction=Sort.Direction.DESC) Pageable page){return projects.findPublishedFiltered(ProjectStatus.PUBLISHED, blankToNull(category), technologyId, page).map(ProjectResponse::from);}
 @GetMapping("/project-categories") List<String> categories(){return projects.findDistinctCategoriesByStatus(ProjectStatus.PUBLISHED);}
 @GetMapping("/projects/{slug}") ProjectResponse detail(@PathVariable String slug){return projects.findBySlugAndStatus(slug,ProjectStatus.PUBLISHED).map(ProjectResponse::from).orElseThrow(()->new IllegalArgumentException("Project not found"));}
 @PostMapping("/admin/projects") ResponseEntity<ProjectResponse> create(@AuthenticationPrincipal Jwt jwt,@Valid @RequestBody ProjectRequest r){admin.requireAdmin(jwt); if(projects.existsBySlug(r.slug())) throw new ConflictException("Slug already exists"); var p=projects.save(new Project(r, selectedTechnologies(r.technologyIds())));return ResponseEntity.status(HttpStatus.CREATED).body(ProjectResponse.from(p));}
 @PutMapping("/admin/projects/{id}") ProjectResponse update(@AuthenticationPrincipal Jwt jwt,@PathVariable UUID id,@Valid @RequestBody ProjectRequest r){admin.requireAdmin(jwt); var p=projects.findById(id).orElseThrow(()->new IllegalArgumentException("Project not found"));if(projects.existsBySlugAndIdNot(r.slug(),id))throw new ConflictException("Slug already exists");p.update(r, selectedTechnologies(r.technologyIds()));return ProjectResponse.from(projects.save(p));}
 @DeleteMapping("/admin/projects/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) void archive(@AuthenticationPrincipal Jwt jwt,@PathVariable UUID id){admin.requireAdmin(jwt);var p=projects.findById(id).orElseThrow(()->new IllegalArgumentException("Project not found"));p.status=ProjectStatus.ARCHIVED;projects.save(p);}
 private Set<Technology> selectedTechnologies(List<UUID> technologyIds){if(technologyIds==null||technologyIds.isEmpty())return Set.of();var ids=new LinkedHashSet<>(technologyIds);var found=new LinkedHashSet<>(technologies.findAllById(ids));if(found.size()!=ids.size())throw new IllegalArgumentException("One or more technologies were not found");return found;}
 private String blankToNull(String value){return value==null||value.isBlank()?null:value.trim();}
}
