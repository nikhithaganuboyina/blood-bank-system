package com.bloodbank.controller;

import com.bloodbank.entity.BloodInventory;
import com.bloodbank.service.BloodInventoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/inventory")
public class BloodInventoryController {

    @Autowired
    private BloodInventoryService inventoryService;

    @GetMapping
    public ResponseEntity<List<BloodInventory>> getAllInventory() {
        return ResponseEntity.ok(inventoryService.getAllInventory());
    }

    @GetMapping("/{bloodGroup}")
    public ResponseEntity<BloodInventory> getInventoryByBloodGroup(@PathVariable String bloodGroup) {
        return ResponseEntity.ok(inventoryService.getInventoryByBloodGroup(bloodGroup));
    }

    @PutMapping("/update")
    public ResponseEntity<BloodInventory> updateInventory(
            @RequestParam("bloodGroup") String bloodGroup,
            @RequestParam("units") Integer units,
            @RequestParam("isAdding") boolean isAdding) {
        return ResponseEntity.ok(inventoryService.updateInventory(bloodGroup, units, isAdding));
    }
}
