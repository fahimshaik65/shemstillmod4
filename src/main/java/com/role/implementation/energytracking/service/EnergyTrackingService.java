package com.role.implementation.energytracking.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import com.role.implementation.devicemanagement.model.Device;
import com.role.implementation.devicemanagement.repository.DeviceRepository;
import com.role.implementation.energytracking.model.EnergyUsage;
import com.role.implementation.energytracking.repository.EnergyUsageRepository;

@Service
public class EnergyTrackingService {

    @Autowired
    private DeviceRepository deviceRepository;

    @Autowired
    private EnergyUsageRepository energyUsageRepository;

    // ⏱ Runs every 1 minute
    @Scheduled(fixedRate = 60000)
    public void calculateEnergyUsage() {

        List<Device> devices = deviceRepository.findAll();

        for (Device device : devices) {

            // Only track devices that are ON
            if (device.isStatus()) {

                // ⚡ Energy Formula:
                // Energy (kWh) = Power (Watts) / 1000 × Time (Hours)
                double powerInKW = device.getPowerRating() / 1000.0;
                double energyUsed = powerInKW * (1.0 / 60.0); // 1 minute

                EnergyUsage usage = new EnergyUsage();
                usage.setDevice(device);
                usage.setEnergyConsumed(energyUsed);
                usage.setTimestamp(LocalDateTime.now());

                energyUsageRepository.save(usage);
            }
        }
    }
}
