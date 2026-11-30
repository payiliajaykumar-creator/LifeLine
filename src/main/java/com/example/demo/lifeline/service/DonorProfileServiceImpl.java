package com.example.demo.lifeline.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.lifeline.model.DonorProfile;
import com.example.demo.lifeline.model.User;
import com.example.demo.lifeline.repository.DonorProfileRepository;
import com.example.demo.lifeline.repository.UserRepository;
import com.example.demo.util.DistanceCalculator;
import com.example.demo.lifeline.dto.NearbyDonorDTO.NearbyDonorDTO;




@Service
public class DonorProfileServiceImpl implements DonorProfileService {

    @Autowired
    private DonorProfileRepository donorProfileRepository;

    @Autowired
    private UserRepository userRepository;

    // Create Donor Profile
    @Override
    public DonorProfile createDonorProfile(DonorProfile donorProfile) {

        Long userId = donorProfile.getUser().getUserId();

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        donorProfile.setUser(user);

        return donorProfileRepository.save(donorProfile);
    }

    // Get All Donors
    @Override
    public List<DonorProfile> getAllDonors() {

        return donorProfileRepository.findAll();
    }

    // Get Donor By ID
    @Override
    public DonorProfile getDonorById(Long donorId) {

        return donorProfileRepository.findById(donorId)
                .orElseThrow(() -> new RuntimeException("Donor not found"));
    }

    // Find Nearby Donors
    @Override
    public List findNearbyDonors(
            String bloodGroup,
            Double latitude,
            Double longitude,
            Double radiusKm) {

        List<DonorProfile> donors =
                donorProfileRepository
                .findByAvailabilityStatusAndUser_BloodGroup(
                        "AVAILABLE", bloodGroup);

        return donors.stream()

                .filter(donor -> donor.getUser() != null)

                .filter(donor ->
                        donor.getUser().getLatitude() != null &&
                        donor.getUser().getLongitude() != null)

                .map(donor -> {

                    double distance = DistanceCalculator.calculateDistance(
                                    latitude,
                                    longitude,
                                    donor.getUser().getLatitude(),
                                    donor.getUser().getLongitude());

                    NearbyDonorDTO dto = new NearbyDonorDTO();

                    dto.setDonorId(donor.getDonorId());
                    dto.setFullName(donor.getUser().getFullName());
                    dto.setBloodGroup(donor.getUser().getBloodGroup());
                    dto.setMobileNumber(donor.getUser().getMobileNumber());
                    dto.setAvailabilityStatus(
                            donor.getAvailabilityStatus());
                    dto.setDistanceKm(distance);

                    return dto;
                })

                .filter(dto -> dto.getDistanceKm() <= radiusKm)

                .toList();
    }


@Override
public List<DonorProfile> findNearbyDonorProfiles(
        String bloodGroup,
        Double latitude,
        Double longitude,
        Double radiusKm) {

    List<DonorProfile> donors =
            donorProfileRepository.findByAvailabilityStatusAndUser_BloodGroup(
                    "AVAILABLE", bloodGroup);

    return donors.stream()
            .filter(donor -> donor.getUser() != null)
            .filter(donor ->
                    donor.getUser().getLatitude() != null &&
                    donor.getUser().getLongitude() != null)
            .filter(donor -> {
                double distance = DistanceCalculator.calculateDistance(
                        latitude,
                        longitude,
                        donor.getUser().getLatitude(),
                        donor.getUser().getLongitude());

                return distance <= radiusKm;
            })
            .toList();
}

}
