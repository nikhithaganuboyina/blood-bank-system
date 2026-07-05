package com.bloodbank.service.impl;

import com.bloodbank.entity.Donation;
import com.bloodbank.exception.ResourceNotFoundException;
import com.bloodbank.repository.DonationRepository;
import com.bloodbank.service.DonationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DonationServiceImpl implements DonationService {

    @Autowired
    private DonationRepository donationRepository;

    @Override
    public Donation createDonation(Donation donation) {
        return donationRepository.save(donation);
    }

    @Override
    public Donation getDonationById(Integer id) {
        return donationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Donation", "id", id));
    }

    @Override
    public List<Donation> getDonationsByDonor(Integer donorId) {
        return donationRepository.findByDonorId(donorId);
    }

    @Override
    public List<Donation> getAllDonations() {
        return donationRepository.findAll();
    }
}
