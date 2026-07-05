package com.bloodbank.service;

import com.bloodbank.entity.Donor;
import java.util.List;

public interface DonorService {
    Donor createDonor(Donor donor);
    Donor getDonorById(Integer id);
    Donor getDonorByUserId(Integer userId);
    List<Donor> getAllDonors();
    Donor updateDonor(Integer id, Donor donor);
    void deleteDonor(Integer id);
    List<Donor> searchDonors(String bloodGroup, String city);
}
