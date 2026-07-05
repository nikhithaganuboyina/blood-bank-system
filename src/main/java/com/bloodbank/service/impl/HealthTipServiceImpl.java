package com.bloodbank.service.impl;

import com.bloodbank.entity.HealthTip;
import com.bloodbank.exception.ResourceNotFoundException;
import com.bloodbank.repository.HealthTipRepository;
import com.bloodbank.service.HealthTipService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HealthTipServiceImpl implements HealthTipService {

    @Autowired
    private HealthTipRepository healthTipRepository;

    @Override
    public HealthTip createHealthTip(HealthTip healthTip) {
        return healthTipRepository.save(healthTip);
    }

    @Override
    public List<HealthTip> getAllHealthTips() {
        return healthTipRepository.findAll();
    }

    @Override
    public List<HealthTip> getHealthTipsByCategory(String category) {
        return healthTipRepository.findByCategory(category);
    }

    @Override
    public void deleteHealthTip(Integer id) {
        HealthTip healthTip = healthTipRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("HealthTip", "id", id));
        healthTipRepository.delete(healthTip);
    }
}
