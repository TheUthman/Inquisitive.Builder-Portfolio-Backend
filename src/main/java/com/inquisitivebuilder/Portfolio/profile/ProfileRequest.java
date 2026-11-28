package com.inquisitivebuilder.Portfolio.profile;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.Email;
import java.util.List;
record ProfileRequest(@NotBlank @Size(max=120) String displayName, @NotBlank @Size(max=180) String headline, @NotBlank @Size(max=500) String shortBio, String biography, @Size(max=120) String location, @Size(max=2048) String avatarUrl, @Size(max=180) String availability, @Size(max=180) String educationQualification, @Size(max=180) String educationInstitution, @Size(max=60) String educationYear, @Size(max=1000) String currentFocus, List<@Size(max=120) String> interests, @Email @Size(max=254) String contactEmail, @Size(max=2048) String githubUrl, @Size(max=2048) String linkedinUrl) {}
