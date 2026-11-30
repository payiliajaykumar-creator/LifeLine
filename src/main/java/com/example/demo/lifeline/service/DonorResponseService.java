package com.example.demo.lifeline.service;

import java.util.List;
import com.example.demo.lifeline.model.DonorResponse;

public interface DonorResponseService {

    DonorResponse saveDonorResponse(DonorResponse donorResponse);

    List<DonorResponse> getAllDonorResponses();

    DonorResponse getDonorResponseById(Long responseId);

    List<DonorResponse> notifyMatchingDonors(
            Long requestId,
            Double radiusKm);

    DonorResponse updateResponseStatus(
            Long responseId,
            String responseStatus);
}