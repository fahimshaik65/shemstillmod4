package com.role.implementation.devicemanagement.service;

import java.util.List;
import java.util.Map;
import com.role.implementation.devicemanagement.model.Device;

public interface DeviceService {

    void addDevice(Device device);

    List<Device> getDevicesForLoggedUser();

    List<Device> getAllDevices();

    void toggleDevice(Long id);

    void deleteDevice(Long id);

    long countTotalDevices();

    long countActiveDevices();

    Map<Long, Double> getTodayEnergyForDevices(List<Device> devices);

    Map<Long, String> getTodayUsageLevelForDevices(List<Device> devices);

    // 🆕 Peak Usage Alert
    Map<Long, Boolean> getTodayPeakUsageAlert(List<Device> devices);
}
