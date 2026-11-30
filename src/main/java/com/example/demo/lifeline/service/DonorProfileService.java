
package com.example.demo.lifeline.service;

import java.util.List;
import com.example.demo.lifeline.model.DonorProfile;

public interface DonorProfileService {

    DonorProfile createDonorProfile(DonorProfile donorProfile);

    List<DonorProfile> getAllDonors();

    DonorProfile getDonorById(Long donorId);

    // Returns DTOs for the Nearby Donors API
    List findNearbyDonors(
            String bloodGroup,
            Double latitude,
            Double longitude,
            Double radiusKm);

    // Returns actual DonorProfile entities for donor matching
    List<DonorProfile> findNearbyDonorProfiles(
            String bloodGroup,
            Double latitude,
            Double longitude,
            Double radiusKm);
}
