
package com.example.demo.lifeline.controller;

import java.util.List;

import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.demo.lifeline.dto.NearbyDonorDTO.NearbyDonorDTO;
import com.example.demo.lifeline.model.DonorProfile;
import com.example.demo.lifeline.service.DonorProfileService;

@RestController
@RequestMapping("/api/donors")
public class DonorProfileController {

    @Autowired
    private DonorProfileService donorProfileService;

    @PostMapping
    public DonorProfile createDonor(
            @RequestBody DonorProfile donorProfile) {

        return donorProfileService.createDonorProfile(donorProfile);
    }

    @GetMapping
    public List<DonorProfile> getAllDonors() {

        return donorProfileService.getAllDonors();
    }

    @GetMapping("/{donorId}")
    public DonorProfile getDonorById(
            @PathVariable Long donorId) {

        return donorProfileService.getDonorById(donorId);
    }
    
    

 // Find Nearby Donors


@GetMapping("/nearby")
public List<DonorProfile> findNearbyDonors(
        @RequestParam String bloodGroup,
        @RequestParam Double latitude,
        @RequestParam Double longitude,
        @RequestParam Double radiusKm) {

    return donorProfileService.findNearbyDonors(
            bloodGroup,
            latitude,
            longitude,
            radiusKm);
}

    
    
    
    
    
}
