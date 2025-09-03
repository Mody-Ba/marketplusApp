package com.tradepro.marketplus.entity;

import com.tradepro.marketplus.enums.Role;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

import java.time.Instant;

@Entity
@Table(name = "users")
public class User {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Column(nullable = false, unique = true)
    private String username; // login (email or phone)

    @NotBlank
    private String password; // hashed (BCrypt) — on ajoutera Spring Security plus tard

    @Enumerated(EnumType.STRING)
    private Role role;

    private String fullName;
    private String phone;
    private String email;

    @ManyToOne(fetch = FetchType.LAZY)
    private Shop shop; // si vendeur, lien vers sa boutique

    private Instant createdAt = Instant.now();

    }

// getters / setters...
