package com.inquisitivebuilder.Portfolio.profile;
import java.time.Instant;
import java.util.List;
record ProfileResponse(String displayName, String headline, String shortBio, String biography, String location, String avatarUrl, String availability, String educationQualification, String educationInstitution, String educationYear, String currentFocus, List<String> interests, Instant updatedAt) { static ProfileResponse from(Profile p) { var interests=p.interests==null||p.interests.isBlank()?List.<String>of():List.of(p.interests.split("\\|")); return new ProfileResponse(p.displayName,p.headline,p.shortBio,p.biography,p.location,p.avatarUrl,p.availability,p.educationQualification,p.educationInstitution,p.educationYear,p.currentFocus,interests,p.updatedAt); } }
