package com.inquisitivebuilder.Portfolio.profile;
import com.inquisitivebuilder.Portfolio.security.AdminAuthorization;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

@RestController @RequestMapping("/api/v1")
class ProfileController {
    private final ProfileRepository profiles; private final AdminAuthorization admin;
    ProfileController(ProfileRepository profiles, AdminAuthorization admin) { this.profiles=profiles; this.admin=admin; }
    @GetMapping("/profile") ResponseEntity<ProfileResponse> get() { return profiles.findFirstByOrderByUpdatedAtDesc().map(ProfileResponse::from).map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build()); }
    @PutMapping("/admin/profile") ProfileResponse update(@AuthenticationPrincipal Jwt jwt, @Valid @RequestBody ProfileRequest request) { admin.requireAdmin(jwt); var p=profiles.findFirstByOrderByUpdatedAtDesc().orElseGet(() -> new Profile(request)); p.update(request); return ProfileResponse.from(profiles.save(p)); }
}
