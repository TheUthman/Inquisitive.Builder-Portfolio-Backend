package com.inquisitivebuilder.Portfolio.profile;
import java.time.Instant;
record ProfileResponse(String displayName, String headline, String shortBio, String biography, String location, String avatarUrl, String availability, Instant updatedAt) { static ProfileResponse from(Profile p) { return new ProfileResponse(p.displayName,p.headline,p.shortBio,p.biography,p.location,p.avatarUrl,p.availability,p.updatedAt); } }
