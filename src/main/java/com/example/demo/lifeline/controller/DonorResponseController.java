
package com.example.demo.lifeline.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.demo.lifeline.model.BloodRequest;
import com.example.demo.lifeline.model.DonorProfile;
import com.example.demo.lifeline.model.DonorResponse;
import com.example.demo.lifeline.repository.BloodRequestRepository;
import com.example.demo.lifeline.repository.DonorProfileRepository;
import com.example.demo.lifeline.service.DonorResponseService;

@RestController
@RequestMapping("/api/donor-responses")
public class DonorResponseController {

    @Autowired
    private DonorResponseService donorResponseService;

    @Autowired
    private BloodRequestRepository bloodRequestRepository;

    @Autowired
    private DonorProfileRepository donorProfileRepository;

    // Submit donor response
    @PostMapping
    public DonorResponse saveDonorResponse(
            @RequestParam Long requestId,
            @RequestParam Long donorId,
            @RequestParam String responseStatus) {

        BloodRequest bloodRequest = bloodRequestRepository.findById(requestId)
                .orElseThrow(() -> new RuntimeException("Blood request not found"));

        DonorProfile donor = donorProfileRepository.findById(donorId)
                .orElseThrow(() -> new RuntimeException("Donor profile not found"));

        DonorResponse donorResponse = new DonorResponse();

        donorResponse.setBloodRequest(bloodRequest);
        donorResponse.setDonor(donor);
        donorResponse.setResponseStatus(responseStatus);

        return donorResponseService.saveDonorResponse(donorResponse);
    }

    // Get all donor responses
    @GetMapping
    public List<DonorResponse> getAllDonorResponses() {
        return donorResponseService.getAllDonorResponses();
    }

    // Get donor response by ID
    @GetMapping("/{responseId}")
    public DonorResponse getDonorResponseById(
            @PathVariable Long responseId) {

        return donorResponseService.getDonorResponseById(responseId);
    }
    

    // Automatically find and notify matching donors
    @PostMapping("/notify/{requestId}")
    public List<DonorResponse> notifyMatchingDonors(
            @PathVariable Long requestId,
            @RequestParam Double radiusKm) {

        return donorResponseService.notifyMatchingDonors(
                requestId, radiusKm);
    }
    
    @PutMapping("/{responseId}")
    public DonorResponse updateResponseStatus(
            @PathVariable Long responseId,
            @RequestParam String responseStatus) {

        return donorResponseService.updateResponseStatus(
                responseId,
                responseStatus);
    }

    
}
