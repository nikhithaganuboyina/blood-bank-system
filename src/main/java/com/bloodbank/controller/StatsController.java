package com.bloodbank.controller;

import com.bloodbank.repository.UserRepository;
import com.bloodbank.repository.DonationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/stats")
public class StatsController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private DonationRepository donationRepository;

    @GetMapping
    public ResponseEntity<?> getStats() {
        Map<String, Object> stats = new HashMap<>();
        
        // Count total users
        long totalUsers = userRepository.count();
        
        // Count donors (role 1 or name ROLE_DONOR)
        long totalDonors = userRepository.countByRoleName("ROLE_DONOR");
        
        // Count hospitals
        long totalHospitals = userRepository.countByRoleName("ROLE_HOSPITAL"); 
        
        // Count donations
        long totalDonations = donationRepository.count();
        
        stats.put("totalDonors", totalDonors);
        stats.put("totalHospitals", totalHospitals);
        stats.put("totalDonations", totalDonations);
        stats.put("livesSaved", totalDonations * 3); // Each donation saves 3 lives typically
        stats.put("pendingRequests", 0); 
        stats.put("bloodUnits", 0); 
        
        return ResponseEntity.ok(stats);
    }
}
