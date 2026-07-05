package com.bloodbank.service.impl;

import com.bloodbank.entity.MedicalHistory;
import com.bloodbank.exception.ResourceNotFoundException;
import com.bloodbank.repository.MedicalHistoryRepository;
import com.bloodbank.service.MedicalHistoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class MedicalHistoryServiceImpl implements MedicalHistoryService {

    @Autowired
    private MedicalHistoryRepository medicalHistoryRepository;

    @Override
    public MedicalHistory createMedicalHistory(MedicalHistory medicalHistory) {
        return medicalHistoryRepository.save(medicalHistory);
    }

    @Override
    public MedicalHistory getMedicalHistoryById(Integer id) {
        return medicalHistoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("MedicalHistory", "id", id));
    }

    @Override
    public MedicalHistory getMedicalHistoryByDonorId(Integer donorId) {
        return medicalHistoryRepository.findByDonorId(donorId)
                .orElseThrow(() -> new ResourceNotFoundException("MedicalHistory", "donorId", donorId));
    }

    @Override
    public MedicalHistory updateMedicalHistory(Integer id, MedicalHistory medicalHistory) {
        MedicalHistory existing = getMedicalHistoryById(id);
        existing.setHasDiseases(medicalHistory.getHasDiseases());
        existing.setDiseasesDetails(medicalHistory.getDiseasesDetails());
        existing.setWeight(medicalHistory.getWeight());
        existing.setBloodPressure(medicalHistory.getBloodPressure());
        existing.setHemoglobinLevel(medicalHistory.getHemoglobinLevel());
        return medicalHistoryRepository.save(existing);
    }
}
