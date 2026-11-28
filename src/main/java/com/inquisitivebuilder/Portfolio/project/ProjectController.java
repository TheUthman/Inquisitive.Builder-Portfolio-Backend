package com.inquisitivebuilder.Portfolio.project;
import com.inquisitivebuilder.Portfolio.security.AdminAuthorization; import com.inquisitivebuilder.Portfolio.common.ConflictException;
import jakarta.validation.Valid; import java.util.UUID;
import org.springframework.data.domain.*; import org.springframework.data.web.PageableDefault; import org.springframework.http.*; import org.springframework.security.core.annotation.AuthenticationPrincipal; import org.springframework.security.oauth2.jwt.Jwt; import org.springframework.web.bind.annotation.*;

@RestController @RequestMapping("/api/v1")
class ProjectController {
 private final ProjectRepository projects; private final AdminAuthorization admin;
 ProjectController(ProjectRepository projects, AdminAuthorization admin){this.projects=projects;this.admin=admin;}
 @GetMapping("/projects") Page<ProjectResponse> list(@PageableDefault(size=12,sort="publishedAt",direction=Sort.Direction.DESC) Pageable page){return projects.findByStatus(ProjectStatus.PUBLISHED,page).map(ProjectResponse::from);}
 @GetMapping("/projects/{slug}") ProjectResponse detail(@PathVariable String slug){return projects.findBySlugAndStatus(slug,ProjectStatus.PUBLISHED).map(ProjectResponse::from).orElseThrow(()->new IllegalArgumentException("Project not found"));}
 @PostMapping("/admin/projects") ResponseEntity<ProjectResponse> create(@AuthenticationPrincipal Jwt jwt,@Valid @RequestBody ProjectRequest r){admin.requireAdmin(jwt); if(projects.existsBySlug(r.slug())) throw new ConflictException("Slug already exists"); var p=projects.save(new Project(r));return ResponseEntity.status(HttpStatus.CREATED).body(ProjectResponse.from(p));}
 @PutMapping("/admin/projects/{id}") ProjectResponse update(@AuthenticationPrincipal Jwt jwt,@PathVariable UUID id,@Valid @RequestBody ProjectRequest r){admin.requireAdmin(jwt); var p=projects.findById(id).orElseThrow(()->new IllegalArgumentException("Project not found"));if(projects.existsBySlugAndIdNot(r.slug(),id))throw new ConflictException("Slug already exists");p.update(r);return ProjectResponse.from(projects.save(p));}
 @DeleteMapping("/admin/projects/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) void archive(@AuthenticationPrincipal Jwt jwt,@PathVariable UUID id){admin.requireAdmin(jwt);var p=projects.findById(id).orElseThrow(()->new IllegalArgumentException("Project not found"));p.status=ProjectStatus.ARCHIVED;projects.save(p);}
}
