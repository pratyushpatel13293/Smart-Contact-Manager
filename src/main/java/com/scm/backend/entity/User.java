package com.scm.backend.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.apache.catalina.authenticator.jaspic.PersistentProviderRegistrations;
import org.hibernate.engine.internal.Cascade;

import java.util.LinkedHashSet;
import java.util.Set;
@Setter
@Getter
@NoArgsConstructor
//@AllArgsConstructor
@Entity
@Table(name = "users")
public class User {

    @Id
    private String id;

    @Column(nullable = false)
    @NotBlank(message = "Name is required")
    @Size(min = 2, max = 50, message = "Name must be 2 to 50 characters")
    private String name;

    @Column(nullable = false, unique = true)
    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email format")
    private String email;

    @Column(nullable = false)
    @NotBlank(message = "Password is required")
    @Size(min = 6, max = 20, message = "Password must be 6 to 20 characters")
    private String password;

    @Lob
    @Size(max = 1000, message = "About section too long")
    private String about;

    @Column(length = 1000)
    @Size(max = 1000, message = "Profile picture URL too long")
    private String profilePicture;

    @NotBlank(message = "Phone number is required")
    @Pattern(
            regexp = "^[6-9]\\d{9}$",
            message = "Invalid Indian phone number"
    )
    private String phoneNumber;

    private boolean emailVerified = false;

    private boolean phoneVerfied = false;

    private boolean enabled = false;

    @NotNull(message = "Provider is required")
    @Enumerated(EnumType.STRING)
    private Provider provider = Provider.SELF;

    @Size(max = 100)
    private String emailToken;

    @OneToMany(
            mappedBy = "user",
            fetch = FetchType.LAZY,
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private Set<Contact> contacts = new LinkedHashSet<>();

}

