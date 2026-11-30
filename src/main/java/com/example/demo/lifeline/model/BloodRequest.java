
package com.example.demo.lifeline.model;

import java.time.LocalDate;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class BloodRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long requestId;

    private String patientName;

    private String bloodGroup;

    private Integer unitsRequired;

    private String hospitalName;

    private String hospitalAddress;

    private String contactNumber;

    private LocalDate requiredDate;

    private String status;
    
    private Double latitude;
    
    private Double longitude;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;
}
