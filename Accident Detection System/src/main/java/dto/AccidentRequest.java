package com.accidentdetection.dto;

public class AccidentRequest {

    private String accidentId;

    private double latitude;

    private double longitude;

    private String severity;

    private String trafficLevel;

    private boolean fireDetected;

    private boolean fogDetected;

    public String getAccidentId() {
        return accidentId;
    }

    public void setAccidentId(String accidentId) {
        this.accidentId = accidentId;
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

    public String getSeverity() {
        return severity;
    }

    public void setSeverity(String severity) {
        this.severity = severity;
    }

    public String getTrafficLevel() {
        return trafficLevel;
    }

    public void setTrafficLevel(String trafficLevel) {
        this.trafficLevel = trafficLevel;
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
}