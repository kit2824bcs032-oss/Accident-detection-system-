package com.accidentdetection.lora;

public class LoRaMessage {

    private String accidentId;
    private double latitude;
    private double longitude;
    private String severity;
    private String trafficLevel;
    private String recommendedRoad;
    private double distanceKm;
    private String destination;

    public LoRaMessage() {
    }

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

    public String getRecommendedRoad() {
        return recommendedRoad;
    }

    public void setRecommendedRoad(String recommendedRoad) {
        this.recommendedRoad = recommendedRoad;
    }

    public double getDistanceKm() {
        return distanceKm;
    }

    public void setDistanceKm(double distanceKm) {
        this.distanceKm = distanceKm;
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }
}