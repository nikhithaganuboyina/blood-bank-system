package com.bloodbank.service;

import com.bloodbank.entity.Hospital;
import java.util.List;

public interface HospitalService {
    Hospital createHospital(Hospital hospital);
    Hospital getHospitalById(Integer id);
    Hospital getHospitalByUserId(Integer userId);
    List<Hospital> getAllHospitals();
    Hospital updateHospital(Integer id, Hospital hospital);
    void deleteHospital(Integer id);
}
