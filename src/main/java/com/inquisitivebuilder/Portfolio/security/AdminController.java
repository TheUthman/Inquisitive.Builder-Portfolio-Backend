package com.inquisitivebuilder.Portfolio.security;
import java.util.Map; import org.springframework.security.core.annotation.AuthenticationPrincipal; import org.springframework.security.oauth2.jwt.Jwt; import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/v1/admin") class AdminController { private final AdminAuthorization admin; AdminController(AdminAuthorization admin){this.admin=admin;} @GetMapping("/me") Map<String,String> me(@AuthenticationPrincipal Jwt jwt){admin.requireAdmin(jwt);return Map.of("clerkUserId",jwt.getSubject());} }
