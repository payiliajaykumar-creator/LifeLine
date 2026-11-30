

package com.example.demo.lifeline.model;

import java.time.LocalDate;

import jakarta.persistence.*;

import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class DonorProfile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long donorId;

    private String donationType;

    private String availabilityStatus;

    private LocalDate lastDonationDate;

    private Integer preferredRadiusKm;

    // One donor profile belongs to one user
    @OneToOne
    @JoinColumn(name = "user_id")
    private User user;

}
