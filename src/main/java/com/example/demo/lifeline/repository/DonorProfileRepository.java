
package com.example.demo.lifeline.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.lifeline.model.DonorProfile;

public interface DonorProfileRepository
        extends JpaRepository<DonorProfile, Long> {

	List<DonorProfile> findByAvailabilityStatusAndUser_BloodGroup(String availabilityStatus, String bloodGroup);
}
