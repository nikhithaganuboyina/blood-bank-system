package com.bloodbank.repository;

import com.bloodbank.entity.HealthTip;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface HealthTipRepository extends JpaRepository<HealthTip, Integer> {
    List<HealthTip> findByCategory(String category);
}
