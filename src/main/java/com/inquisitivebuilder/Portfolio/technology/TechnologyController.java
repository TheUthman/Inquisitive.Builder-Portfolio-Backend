package com.inquisitivebuilder.Portfolio.technology;

import com.inquisitivebuilder.Portfolio.common.ConflictException;
import com.inquisitivebuilder.Portfolio.security.AdminAuthorization;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.util.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

@RestController
class TechnologyController {
    private final TechnologyRepository technologies;
    private final AdminAuthorization admin;

    TechnologyController(TechnologyRepository technologies, AdminAuthorization admin) {
        this.technologies = technologies;
        this.admin = admin;
    }

    @GetMapping("/api/v1/technologies")
    List<TechnologyResponse> list() {
        return technologies.findAllByOrderBySortOrderAscNameAsc().stream().map(TechnologyResponse::from).toList();
    }

    @PostMapping("/api/v1/admin/technologies")
    ResponseEntity<TechnologyResponse> create(@AuthenticationPrincipal Jwt jwt, @Valid @RequestBody TechnologyRequest request) {
        admin.requireAdmin(jwt);
        if (technologies.existsByNameIgnoreCase(request.name())) {
            throw new ConflictException("Technology already exists");
        }
        var technology = new Technology();
        technology.name = request.name().trim();
        technology.category = request.category().trim();
        technology.iconName = request.iconName();
        technology.description = request.description();
        technology.sortOrder = request.sortOrder();
        return ResponseEntity.status(HttpStatus.CREATED).body(TechnologyResponse.from(technologies.save(technology)));
    }

    @DeleteMapping("/api/v1/admin/technologies/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    void delete(@AuthenticationPrincipal Jwt jwt, @PathVariable UUID id) {
        admin.requireAdmin(jwt);
        if (!technologies.existsById(id)) {
            throw new IllegalArgumentException("Technology not found");
        }
        technologies.deleteById(id);
    }
}

record TechnologyRequest(@NotBlank @Size(max = 100) String name, @NotBlank @Size(max = 100) String category, @Size(max = 120) String iconName, @Size(max = 500) String description, int sortOrder) { }
record TechnologyResponse(UUID id,String name,String category,String iconName,String description,int sortOrder){static TechnologyResponse from(Technology t){return new TechnologyResponse(t.id,t.name,t.category,t.iconName,t.description,t.sortOrder);}}
