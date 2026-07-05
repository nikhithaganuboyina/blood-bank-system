package com.bloodbank.service;

import com.bloodbank.entity.MedicalHistory;

public interface MedicalHistoryService {
    MedicalHistory createMedicalHistory(MedicalHistory medicalHistory);
    MedicalHistory getMedicalHistoryById(Integer id);
    MedicalHistory getMedicalHistoryByDonorId(Integer donorId);
    MedicalHistory updateMedicalHistory(Integer id, MedicalHistory medicalHistory);
}
