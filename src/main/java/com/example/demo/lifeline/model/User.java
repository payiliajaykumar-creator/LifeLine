
package com.example.demo.lifeline.model;

import java.time.LocalDateTime;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

import lombok.*;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Getter
@Setter
@Entity
@NoArgsConstructor
@AllArgsConstructor
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long userId;

    @NotBlank
    private String fullName;

    @NotBlank
    @Email
    private String email;

    @NotBlank
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private String password;

    @NotBlank
    private String mobileNumber;

    private String bloodGroup;

    @NotBlank
    private String role;

    private LocalDateTime createdDate;

    private Double latitude;

    private Double longitude;

    // One user can have one donor profile
    @OneToOne(mappedBy = "user")
    @JsonIgnore
    private DonorProfile donorProfile;

}
