package com.accidentdetection.power;

public class PowerData {

    private double solarVoltage;
    private double batteryVoltage;
    private double batteryPercentage;
    private boolean charging;

    public double getSolarVoltage() {
        return solarVoltage;
    }

    public void setSolarVoltage(double solarVoltage) {
        this.solarVoltage = solarVoltage;
    }

    public double getBatteryVoltage() {
        return batteryVoltage;
    }

    public void setBatteryVoltage(double batteryVoltage) {
        this.batteryVoltage = batteryVoltage;
    }

    public double getBatteryPercentage() {
        return batteryPercentage;
    }

    public void setBatteryPercentage(double batteryPercentage) {
        this.batteryPercentage = batteryPercentage;
    }

    public boolean isCharging() {
        return charging;
    }

    public void setCharging(boolean charging) {
        this.charging = charging;
    }
}