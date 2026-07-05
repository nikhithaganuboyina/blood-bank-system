package com.bloodbank.controller;

import com.bloodbank.entity.HealthTip;
import com.bloodbank.service.HealthTipService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/healthtips")
public class HealthTipController {

    @Autowired
    private HealthTipService healthTipService;

    @PostMapping
    public ResponseEntity<HealthTip> createHealthTip(@RequestBody HealthTip healthTip) {
        return new ResponseEntity<>(healthTipService.createHealthTip(healthTip), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<HealthTip>> getAllHealthTips() {
        return ResponseEntity.ok(healthTipService.getAllHealthTips());
    }

    @GetMapping("/category/{category}")
    public ResponseEntity<List<HealthTip>> getHealthTipsByCategory(@PathVariable String category) {
        return ResponseEntity.ok(healthTipService.getHealthTipsByCategory(category));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteHealthTip(@PathVariable Integer id) {
        healthTipService.deleteHealthTip(id);
        return ResponseEntity.ok("Health Tip deleted successfully.");
    }
}
