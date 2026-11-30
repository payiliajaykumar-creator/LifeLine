
package com.example.demo.lifeline.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.lifeline.model.BloodRequest;
import com.example.demo.lifeline.model.DonorProfile;
import com.example.demo.lifeline.model.DonorResponse;
import com.example.demo.lifeline.repository.BloodRequestRepository;
import com.example.demo.lifeline.repository.DonorResponseRepository;

@Service
public class DonorResponseServiceImpl implements DonorResponseService {

    @Autowired
    private DonorResponseRepository donorResponseRepository;

    @Autowired
    private BloodRequestRepository bloodRequestRepository;

    @Autowired
    private DonorProfileService donorProfileService;

    @Override
    public DonorResponse saveDonorResponse(DonorResponse donorResponse) {
        return donorResponseRepository.save(donorResponse);
    }

    @Override
    public List<DonorResponse> getAllDonorResponses() {
        return donorResponseRepository.findAll();
    }

    @Override
    public DonorResponse getDonorResponseById(Long responseId) {
        return donorResponseRepository.findById(responseId)
                .orElseThrow(() -> new RuntimeException("Donor response not found"));
    }

    @Override
    public List<DonorResponse> notifyMatchingDonors(
            Long requestId, Double radiusKm) {

        // 1. Find emergency blood request
        BloodRequest bloodRequest = bloodRequestRepository.findById(requestId)
                .orElseThrow(() -> new RuntimeException("Blood request not found"));

        // 2. Find matching nearby donors
        List<DonorProfile> donors = donorProfileService.findNearbyDonorProfiles(
                bloodRequest.getBloodGroup(),
                bloodRequest.getLatitude(),
                bloodRequest.getLongitude(),
                radiusKm);

        // 3. Create pending responses
        List<DonorResponse> responses = new ArrayList<>();

        for (DonorProfile donor : donors) {

            DonorResponse response = new DonorResponse();

            response.setBloodRequest(bloodRequest);
            response.setDonor(donor);
            response.setResponseStatus("PENDING");

            responses.add(response);
        }

        // 4. Save all responses
        return donorResponseRepository.saveAll(responses);
    }
    
    
    @Override
    public DonorResponse updateResponseStatus(
            Long responseId,
            String responseStatus) {

        DonorResponse response = donorResponseRepository.findById(responseId)
                .orElseThrow(() -> new RuntimeException("Donor response not found"));

        response.setResponseStatus(responseStatus);

        return donorResponseRepository.save(response);
    }
    
}
