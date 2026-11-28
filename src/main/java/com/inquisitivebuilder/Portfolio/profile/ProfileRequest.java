package com.inquisitivebuilder.Portfolio.profile;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
record ProfileRequest(@NotBlank @Size(max=120) String displayName, @NotBlank @Size(max=180) String headline, @NotBlank @Size(max=500) String shortBio, String biography, @Size(max=120) String location, @Size(max=2048) String avatarUrl, @Size(max=180) String availability) {}
