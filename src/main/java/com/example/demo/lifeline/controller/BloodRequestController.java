
package com.example.demo.lifeline.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.demo.lifeline.model.BloodRequest;
import com.example.demo.lifeline.service.BloodRequestService;

@RestController
@RequestMapping("/api/blood-requests")
public class BloodRequestController {

    @Autowired
    private BloodRequestService bloodRequestService;

    // Create blood request
    @PostMapping
    public BloodRequest createBloodRequest(@RequestBody BloodRequest bloodRequest) {

        return bloodRequestService.createBloodRequest(bloodRequest);
    }

    // Get all blood requests
    @GetMapping
    public List<BloodRequest> getAllBloodRequests() {

        return bloodRequestService.getAllBloodRequests();
    }

    // Get blood request by ID
    @GetMapping("/{id}")
    public BloodRequest getBloodRequestById(@PathVariable Long id) {

        return bloodRequestService.getBloodRequestById(id);
    }
}
