package com.bloodbank.repository;

import com.bloodbank.entity.MedicalHistory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface MedicalHistoryRepository extends JpaRepository<MedicalHistory, Integer> {
    Optional<MedicalHistory> findByDonorId(Integer donorId);
}
