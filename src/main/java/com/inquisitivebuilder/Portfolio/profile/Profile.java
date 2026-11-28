package com.inquisitivebuilder.Portfolio.profile;

import java.time.Instant;
import java.util.UUID;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity @Table(name = "profiles")
class Profile {
    @Id UUID id = UUID.randomUUID();
    String displayName; String headline; String shortBio; String biography; String location; String avatarUrl; String availability;
    Instant updatedAt = Instant.now();
    protected Profile() {}
    Profile(ProfileRequest r) { update(r); }
    void update(ProfileRequest r) { displayName=r.displayName(); headline=r.headline(); shortBio=r.shortBio(); biography=r.biography(); location=r.location(); avatarUrl=r.avatarUrl(); availability=r.availability(); updatedAt=Instant.now(); }
}
