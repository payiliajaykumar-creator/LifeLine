
package com.example.demo.lifeline.dto.NearbyDonorDTO;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class NearbyDonorDTO {

    private Long donorId;

    private String fullName;

    private String bloodGroup;

    private String mobileNumber;

    private String availabilityStatus;

    private Double distanceKm;
}
