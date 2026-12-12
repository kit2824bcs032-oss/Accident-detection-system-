package com.accidentdetection.sensor;

import org.springframework.stereotype.Service;

@Service
public class TrafficService {

    private int latestVehicleCount = 0;
    private String latestTrafficLevel = "UNKNOWN";

    public void updateTraffic(int vehicleCount) {

        latestVehicleCount = vehicleCount;

        if (vehicleCount <= 10) {
            latestTrafficLevel = "LOW";
        } else if (vehicleCount <= 25) {
            latestTrafficLevel = "MEDIUM";
        } else {
            latestTrafficLevel = "HIGH";
        }
    }

    public int getLatestVehicleCount() {
        return latestVehicleCount;
    }

    public String getLatestTrafficLevel() {
        return latestTrafficLevel;
    }
}