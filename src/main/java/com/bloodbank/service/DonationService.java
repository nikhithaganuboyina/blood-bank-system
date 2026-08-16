package com.bloodbank.service;

import com.bloodbank.entity.Donation;
import java.util.List;

public interface DonationService {
    Donation createDonation(Donation donation);
    Donation getDonationById(Integer id);
    List<Donation> getDonationsByDonor(Integer donorId);
    List<Donation> getAllDonations();
    Donation updateDonationStatus(Integer id, String status);
}
