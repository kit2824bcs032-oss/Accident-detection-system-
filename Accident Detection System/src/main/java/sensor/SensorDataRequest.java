package com.accidentdetection.sensor;

public class SensorDataRequest {

    private double accelerationX;
    private double accelerationY;
    private double accelerationZ;
    private double tilt;
    private boolean vibrationDetected;
    private boolean fireDetected;
    private boolean fogDetected;
    private double latitude;
    private double longitude;

    public double getAccelerationX() {
        return accelerationX;
    }

    public void setAccelerationX(double accelerationX) {
        this.accelerationX = accelerationX;
    }

    public double getAccelerationY() {
        return accelerationY;
    }

    public void setAccelerationY(double accelerationY) {
        this.accelerationY = accelerationY;
    }

    public double getAccelerationZ() {
        return accelerationZ;
    }

    public void setAccelerationZ(double accelerationZ) {
        this.accelerationZ = accelerationZ;
    }

    public double getTilt() {
        return tilt;
    }

    public void setTilt(double tilt) {
        this.tilt = tilt;
    }

    public boolean isVibrationDetected() {
        return vibrationDetected;
    }

    public void setVibrationDetected(boolean vibrationDetected) {
        this.vibrationDetected = vibrationDetected;
    }

    public boolean isFireDetected() {
        return fireDetected;
    }

    public void setFireDetected(boolean fireDetected) {
        this.fireDetected = fireDetected;
    }

    public boolean isFogDetected() {
        return fogDetected;
    }

    public void setFogDetected(boolean fogDetected) {
        this.fogDetected = fogDetected;
    }

    public double getLatitude() {
        return latitude;
    }

    public void setLatitude(double latitude) {
        this.latitude = latitude;
    }

    public double getLongitude() {
        return longitude;
    }

    public void setLongitude(double longitude) {
        this.longitude = longitude;
    }
}