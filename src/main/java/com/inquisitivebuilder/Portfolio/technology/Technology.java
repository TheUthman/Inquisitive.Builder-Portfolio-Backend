package com.inquisitivebuilder.Portfolio.technology;
import java.util.UUID; import jakarta.persistence.*;
@Entity @Table(name="technologies") class Technology { @Id UUID id=UUID.randomUUID(); @Column(unique=true) String name; String category; String iconName; String description; int sortOrder; protected Technology(){} }
