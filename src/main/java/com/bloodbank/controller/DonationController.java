package com.bloodbank.controller;

import com.bloodbank.entity.Donation;
import com.bloodbank.service.DonationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import com.bloodbank.entity.Donor;
import com.bloodbank.entity.User;
import com.bloodbank.repository.DonorRepository;
import com.bloodbank.repository.UserRepository;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.List;

@RestController
@RequestMapping("/api/donations")
public class DonationController {

    @Autowired
    private DonationService donationService;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private DonorRepository donorRepository;

    @PostMapping
    public ResponseEntity<Donation> createDonation(@RequestBody Donation donation) {
        return new ResponseEntity<>(donationService.createDonation(donation), HttpStatus.CREATED);
    }

    @PostMapping("/schedule")
    public ResponseEntity<?> scheduleDonation(@RequestBody Map<String, Object> payload) {
        try {
            Integer userId = Integer.parseInt(payload.get("userId").toString());
            String bloodGroup = payload.get("bloodGroup").toString();
            Integer units = Integer.parseInt(payload.get("unitsDonated").toString());
            
            User user = userRepository.findById(userId).orElseThrow(() -> new RuntimeException("User not found"));
            
            Donor donor = user.getDonor();
            if (donor == null) {
                donor = new Donor();
                donor.setUser(user);
                donor.setBloodGroup(bloodGroup);
                donor.setContactNumber(payload.getOrDefault("contactNumber", "").toString());
                donor.setCity(payload.getOrDefault("city", "").toString());
                donor = donorRepository.save(donor);
            }
            
            Donation donation = new Donation();
            donation.setDonor(donor);
            donation.setBloodGroup(bloodGroup);
            donation.setUnitsDonated(units);
            donation.setStatus("PENDING");
            
            donationService.createDonation(donation);
            
            return ResponseEntity.ok(Map.of("message", "Donation scheduled successfully!"));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("message", e.getMessage()));
        }
    }

    @GetMapping
    public ResponseEntity<List<Donation>> getAllDonations() {
        return ResponseEntity.ok(donationService.getAllDonations());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Donation> getDonationById(@PathVariable Integer id) {
        return ResponseEntity.ok(donationService.getDonationById(id));
    }

    @GetMapping("/donor/{donorId}")
    public ResponseEntity<List<Donation>> getDonationsByDonor(@PathVariable Integer donorId) {
        return ResponseEntity.ok(donationService.getDonationsByDonor(donorId));
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<Donation> updateDonationStatus(@PathVariable Integer id, @RequestBody Map<String, String> payload) {
        String status = payload.get("status");
        return ResponseEntity.ok(donationService.updateDonationStatus(id, status));
    }
}
