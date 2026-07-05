package com.bloodbank.service;

import com.bloodbank.entity.HealthTip;
import java.util.List;

public interface HealthTipService {
    HealthTip createHealthTip(HealthTip healthTip);
    List<HealthTip> getAllHealthTips();
    List<HealthTip> getHealthTipsByCategory(String category);
    void deleteHealthTip(Integer id);
}
