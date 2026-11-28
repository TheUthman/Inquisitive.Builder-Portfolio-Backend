package com.inquisitivebuilder.Portfolio.technology;
import java.util.*; import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/v1/technologies") class TechnologyController { private final TechnologyRepository technologies; TechnologyController(TechnologyRepository technologies){this.technologies=technologies;} @GetMapping List<TechnologyResponse> list(){return technologies.findAllByOrderBySortOrderAscNameAsc().stream().map(TechnologyResponse::from).toList();} }
record TechnologyResponse(UUID id,String name,String category,String iconName,String description,int sortOrder){static TechnologyResponse from(Technology t){return new TechnologyResponse(t.id,t.name,t.category,t.iconName,t.description,t.sortOrder);}}
