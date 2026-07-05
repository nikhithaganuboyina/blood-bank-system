package com.bloodbank.repository;

import com.bloodbank.entity.BloodRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BloodRequestRepository extends JpaRepository<BloodRequest, Integer> {
    List<BloodRequest> findByHospitalId(Integer hospitalId);
    List<BloodRequest> findByStatus(String status);
    List<BloodRequest> findByBloodGroupAndStatus(String bloodGroup, String status);
}
