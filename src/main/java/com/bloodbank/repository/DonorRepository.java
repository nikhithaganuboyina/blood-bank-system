package com.bloodbank.repository;

import com.bloodbank.entity.Donor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface DonorRepository extends JpaRepository<Donor, Integer> {
    Optional<Donor> findByUserId(Integer userId);
    List<Donor> findByBloodGroupAndCityAndIsAvailableTrue(String bloodGroup, String city);
    List<Donor> findByBloodGroupAndIsAvailableTrue(String bloodGroup);
}
