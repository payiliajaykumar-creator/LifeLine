
package com.example.demo.lifeline.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.lifeline.model.BloodRequest;

public interface BloodRequestRepository extends JpaRepository<BloodRequest, Long> {

}
