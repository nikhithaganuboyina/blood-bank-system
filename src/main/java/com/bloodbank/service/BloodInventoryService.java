package com.bloodbank.service;

import com.bloodbank.entity.BloodInventory;
import java.util.List;

public interface BloodInventoryService {
    BloodInventory updateInventory(String bloodGroup, Integer units, boolean isAdding);
    BloodInventory getInventoryByBloodGroup(String bloodGroup);
    List<BloodInventory> getAllInventory();
}
