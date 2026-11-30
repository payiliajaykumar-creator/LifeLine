
package com.example.demo.lifeline.service;

import java.util.List;

import com.example.demo.lifeline.model.BloodRequest;

public interface BloodRequestService {

    BloodRequest createBloodRequest(BloodRequest bloodRequest);

    List<BloodRequest> getAllBloodRequests();

    BloodRequest getBloodRequestById(Long requestId);

}
