package com.bloodbank.service.impl;

import com.bloodbank.entity.Hospital;
import com.bloodbank.exception.ResourceNotFoundException;
import com.bloodbank.repository.HospitalRepository;
import com.bloodbank.service.HospitalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HospitalServiceImpl implements HospitalService {

    @Autowired
    private HospitalRepository hospitalRepository;

    @Override
    public Hospital createHospital(Hospital hospital) {
        return hospitalRepository.save(hospital);
    }

    @Override
    public Hospital getHospitalById(Integer id) {
        return hospitalRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Hospital", "id", id));
    }

    @Override
    public Hospital getHospitalByUserId(Integer userId) {
        return hospitalRepository.findByUserId(userId)
                .orElseThrow(() -> new ResourceNotFoundException("Hospital", "userId", userId));
    }

    @Override
    public List<Hospital> getAllHospitals() {
        return hospitalRepository.findAll();
    }

    @Override
    public Hospital updateHospital(Integer id, Hospital hospital) {
        Hospital existing = getHospitalById(id);
        existing.setHospitalName(hospital.getHospitalName());
        existing.setContactPerson(hospital.getContactPerson());
        existing.setContactNumber(hospital.getContactNumber());
        existing.setAddress(hospital.getAddress());
        existing.setCity(hospital.getCity());
        existing.setArea(hospital.getArea());
        return hospitalRepository.save(existing);
    }

    @Override
    public void deleteHospital(Integer id) {
        Hospital hospital = getHospitalById(id);
        hospitalRepository.delete(hospital);
    }
}
