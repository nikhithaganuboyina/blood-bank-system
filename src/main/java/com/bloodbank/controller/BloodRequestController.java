package com.bloodbank.controller;

import com.bloodbank.entity.BloodRequest;
import com.bloodbank.service.BloodRequestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/requests")
public class BloodRequestController {

    @Autowired
    private BloodRequestService requestService;

    @PostMapping
    public ResponseEntity<BloodRequest> createRequest(@RequestBody BloodRequest request) {
        return new ResponseEntity<>(requestService.createBloodRequest(request), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<BloodRequest>> getAllRequests() {
        return ResponseEntity.ok(requestService.getAllRequests());
    }

    @GetMapping("/{id}")
    public ResponseEntity<BloodRequest> getRequestById(@PathVariable Integer id) {
        return ResponseEntity.ok(requestService.getBloodRequestById(id));
    }

    @GetMapping("/hospital/{hospitalId}")
    public ResponseEntity<List<BloodRequest>> getRequestsByHospital(@PathVariable Integer hospitalId) {
        return ResponseEntity.ok(requestService.getRequestsByHospital(hospitalId));
    }

    @GetMapping("/pending")
    public ResponseEntity<List<BloodRequest>> getPendingRequests() {
        return ResponseEntity.ok(requestService.getPendingRequests());
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<BloodRequest> updateRequestStatus(
            @PathVariable Integer id,
            @RequestParam("status") String status) {
        return ResponseEntity.ok(requestService.updateRequestStatus(id, status));
    }
}
