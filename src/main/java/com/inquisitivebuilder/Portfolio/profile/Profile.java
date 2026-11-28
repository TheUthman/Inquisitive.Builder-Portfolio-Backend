package com.inquisitivebuilder.Portfolio.profile;

import java.time.Instant;
import java.util.UUID;
import java.util.stream.Collectors;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity @Table(name = "profiles")
class Profile {
    @Id UUID id = UUID.randomUUID();
    String displayName; String headline; String shortBio; String biography; String location; String avatarUrl; String availability;
    String educationQualification; String educationInstitution; String educationYear; String currentFocus; String interests; String contactEmail; String githubUrl; String linkedinUrl;
    Instant updatedAt = Instant.now();
    protected Profile() {}
    Profile(ProfileRequest r) { update(r); }
    void update(ProfileRequest r) { displayName=r.displayName(); headline=r.headline(); shortBio=r.shortBio(); biography=r.biography(); location=r.location(); avatarUrl=r.avatarUrl(); availability=r.availability(); educationQualification=r.educationQualification(); educationInstitution=r.educationInstitution(); educationYear=r.educationYear(); currentFocus=r.currentFocus(); interests=r.interests()==null?null:r.interests().stream().map(String::trim).filter(value->!value.isEmpty()).collect(Collectors.joining("|")); contactEmail=r.contactEmail(); githubUrl=r.githubUrl(); linkedinUrl=r.linkedinUrl(); updatedAt=Instant.now(); }
}
