
package com.example.demo.lifeline.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.lifeline.model.BloodRequest;
import com.example.demo.lifeline.repository.BloodRequestRepository;

@Service
public class BloodRequestServiceImpl implements BloodRequestService {

    @Autowired
    private BloodRequestRepository bloodRequestRepository;

    @Override
    public BloodRequest createBloodRequest(BloodRequest bloodRequest) {
        return bloodRequestRepository.save(bloodRequest);
    }

    /**
     *
     */
    @Override
    public List<BloodRequest> getAllBloodRequests() {
        return bloodRequestRepository.findAll();
    }

    @Override
    public BloodRequest getBloodRequestById(Long requestId) {
        return bloodRequestRepository.findById(requestId)
                .orElseThrow(() -> new RuntimeException("Blood Request not found"));
    }
}

