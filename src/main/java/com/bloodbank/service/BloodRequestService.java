package com.bloodbank.service;

import com.bloodbank.entity.BloodRequest;
import java.util.List;

public interface BloodRequestService {
    BloodRequest createBloodRequest(BloodRequest request);
    BloodRequest getBloodRequestById(Integer id);
    List<BloodRequest> getRequestsByHospital(Integer hospitalId);
    List<BloodRequest> getPendingRequests();
    BloodRequest updateRequestStatus(Integer id, String status);
    List<BloodRequest> getAllRequests();
}
