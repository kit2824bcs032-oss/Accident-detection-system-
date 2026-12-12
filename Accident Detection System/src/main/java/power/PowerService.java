package com.accidentdetection.power;

import org.springframework.stereotype.Service;

@Service
public class PowerService {

    public String getPowerStatus(PowerData powerData) {

        if (powerData.getBatteryPercentage() <= 20) {
            return "LOW_BATTERY";
        }

        if (powerData.isCharging()) {
            return "CHARGING";
        }

        return "BATTERY_NORMAL";
    }

    public String getSolarStatus(PowerData powerData) {

        if (powerData.getSolarVoltage() >= 5.0) {
            return "SOLAR_ACTIVE";
        }

        return "SOLAR_LOW";
    }
}