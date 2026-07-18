package com.bloodbank.service.impl;

import com.bloodbank.entity.BloodRequest;
import com.bloodbank.entity.Hospital;
import com.bloodbank.exception.ResourceNotFoundException;
import com.bloodbank.repository.BloodRequestRepository;
import com.bloodbank.repository.HospitalRepository;
import com.bloodbank.service.BloodRequestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BloodRequestServiceImpl implements BloodRequestService {

    @Autowired
    private BloodRequestRepository requestRepository;

    @Autowired
    private HospitalRepository hospitalRepository;

    @Override
    public BloodRequest createBloodRequest(BloodRequest request) {
        if (request.getHospital() != null && request.getHospital().getId() != null) {
            // Frontend passes userId instead of hospitalId, so we resolve it here
            Hospital hospital = hospitalRepository.findByUserId(request.getHospital().getId())
                    .orElseThrow(() -> new RuntimeException("Hospital profile not found for this user"));
            request.setHospital(hospital);
        }
        return requestRepository.save(request);
    }

    @Override
    public BloodRequest getBloodRequestById(Integer id) {
        return requestRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("BloodRequest", "id", id));
    }

    @Override
    public List<BloodRequest> getRequestsByHospital(Integer hospitalId) {
        // Frontend passes userId, so resolve actual hospital ID
        Hospital hospital = hospitalRepository.findByUserId(hospitalId)
                .orElse(null);
        if (hospital == null) {
            return List.of();
        }
        return requestRepository.findByHospitalId(hospital.getId());
    }

    @Override
    public List<BloodRequest> getPendingRequests() {
        return requestRepository.findByStatus("PENDING");
    }

    @Override
    public BloodRequest updateRequestStatus(Integer id, String status) {
        BloodRequest request = getBloodRequestById(id);
        request.setStatus(status);
        return requestRepository.save(request);
    }

    @Override
    public List<BloodRequest> getAllRequests() {
        return requestRepository.findAll();
    }
}
