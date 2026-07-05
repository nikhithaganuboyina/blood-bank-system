package com.bloodbank.service.impl;

import com.bloodbank.entity.BloodInventory;
import com.bloodbank.exception.ResourceNotFoundException;
import com.bloodbank.repository.BloodInventoryRepository;
import com.bloodbank.service.BloodInventoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;

@Service
public class BloodInventoryServiceImpl implements BloodInventoryService {

    @Autowired
    private BloodInventoryRepository inventoryRepository;

    @Override
    public BloodInventory updateInventory(String bloodGroup, Integer units, boolean isAdding) {
        BloodInventory inventory = inventoryRepository.findByBloodGroup(bloodGroup)
                .orElseGet(() -> {
                    BloodInventory newInventory = new BloodInventory();
                    newInventory.setBloodGroup(bloodGroup);
                    newInventory.setUnitsAvailable(0);
                    return newInventory;
                });

        if (isAdding) {
            inventory.setUnitsAvailable(inventory.getUnitsAvailable() + units);
        } else {
            if (inventory.getUnitsAvailable() >= units) {
                inventory.setUnitsAvailable(inventory.getUnitsAvailable() - units);
            } else {
                throw new RuntimeException("Not enough blood units available for group: " + bloodGroup);
            }
        }
        return inventoryRepository.save(inventory);
    }

    @Override
    public BloodInventory getInventoryByBloodGroup(String bloodGroup) {
        return inventoryRepository.findByBloodGroup(bloodGroup)
                .orElseThrow(() -> new ResourceNotFoundException("BloodInventory", "bloodGroup", bloodGroup));
    }

    @Override
    public List<BloodInventory> getAllInventory() {
        List<BloodInventory> inventory = inventoryRepository.findAll();
        List<String> allGroups = Arrays.asList("A+", "A-", "B+", "B-", "O+", "O-", "AB+", "AB-");
        
        boolean wasUpdated = false;
        for (String group : allGroups) {
            boolean exists = inventory.stream().anyMatch(inv -> inv.getBloodGroup().equals(group));
            if (!exists) {
                BloodInventory newInv = new BloodInventory();
                newInv.setBloodGroup(group);
                newInv.setUnitsAvailable(0);
                inventoryRepository.save(newInv);
                inventory.add(newInv);
                wasUpdated = true;
            }
        }
        
        return inventory;
    }
}
