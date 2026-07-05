package com.bloodbank.service.impl;

import com.bloodbank.entity.BloodRequest;
import com.bloodbank.exception.ResourceNotFoundException;
import com.bloodbank.repository.BloodRequestRepository;
import com.bloodbank.service.BloodRequestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BloodRequestServiceImpl implements BloodRequestService {

    @Autowired
    private BloodRequestRepository requestRepository;

    @Override
    public BloodRequest createBloodRequest(BloodRequest request) {
        return requestRepository.save(request);
    }

    @Override
    public BloodRequest getBloodRequestById(Integer id) {
        return requestRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("BloodRequest", "id", id));
    }

    @Override
    public List<BloodRequest> getRequestsByHospital(Integer hospitalId) {
        return requestRepository.findByHospitalId(hospitalId);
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
