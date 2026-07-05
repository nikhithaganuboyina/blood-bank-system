package com.bloodbank.service.impl;

import com.bloodbank.entity.Donor;
import com.bloodbank.exception.ResourceNotFoundException;
import com.bloodbank.repository.DonorRepository;
import com.bloodbank.service.DonorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DonorServiceImpl implements DonorService {

    @Autowired
    private DonorRepository donorRepository;

    @Override
    public Donor createDonor(Donor donor) {
        return donorRepository.save(donor);
    }

    @Override
    public Donor getDonorById(Integer id) {
        return donorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Donor", "id", id));
    }

    @Override
    public Donor getDonorByUserId(Integer userId) {
        return donorRepository.findByUserId(userId)
                .orElseThrow(() -> new ResourceNotFoundException("Donor", "userId", userId));
    }

    @Override
    public List<Donor> getAllDonors() {
        return donorRepository.findAll();
    }

    @Override
    public Donor updateDonor(Integer id, Donor donor) {
        Donor existingDonor = getDonorById(id);
        existingDonor.setBloodGroup(donor.getBloodGroup());
        existingDonor.setContactNumber(donor.getContactNumber());
        existingDonor.setAddress(donor.getAddress());
        existingDonor.setCity(donor.getCity());
        existingDonor.setArea(donor.getArea());
        existingDonor.setIsAvailable(donor.getIsAvailable());
        return donorRepository.save(existingDonor);
    }

    @Override
    public void deleteDonor(Integer id) {
        Donor donor = getDonorById(id);
        donorRepository.delete(donor);
    }

    @Override
    public List<Donor> searchDonors(String bloodGroup, String city) {
        if (city != null && !city.isEmpty()) {
            return donorRepository.findByBloodGroupAndCityAndIsAvailableTrue(bloodGroup, city);
        }
        return donorRepository.findByBloodGroupAndIsAvailableTrue(bloodGroup);
    }
}
