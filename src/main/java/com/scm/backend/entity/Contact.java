package com.scm.backend.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;

@Entity
@Table(name ="user_contacts")
@Getter
@Setter
@NoArgsConstructor
//@AllArgsConstructor
public class Contact {

    @Id
    private String id;

    @NotBlank(message = "Name is required")
    @Size(min = 2, max = 50, message = "Name must be 2 to 50 characters")
    private String name;

    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email format")
    private String email;

    @NotBlank(message = "Phone number is required")
    @Pattern(
            regexp = "^[6-9]\\d{9}$",
            message = "Invalid Indian phone number"
    )
    private String phoneNumber;

    @Size(max = 200, message = "Address too long")
    private String address;

    @Size(max = 1000, message = "Picture URL too long")
    private String picture;

    @Lob
    @Size(max = 2000, message = "Description too long")
    private String description;

    private boolean favorite = false;

    @Pattern(
            regexp = "^(https?://)?(www\\.)?.+$",
            message = "Invalid website URL"
    )
    private String websiteLink;

    @Pattern(
            regexp = "^(https?://)?(www\\.)?linkedin\\.com/.*$",
            message = "Invalid LinkedIn URL"
    )
    private String linkedInLink;

    @Pattern(
            regexp = "^(https?://)?(www\\.)?instagram\\.com/.*$",
            message = "Invalid Instagram URL"
    )
    private String instagramLink;

    @Size(max = 200)
    private String cloudinaryImagePublicId;

    @ManyToOne
    private User user;
}
