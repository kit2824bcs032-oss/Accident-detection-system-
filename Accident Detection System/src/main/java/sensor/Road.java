package com.accidentdetection.sensor;

public class Road {

    private String roadName;
    private String startPoint;
    private String endPoint;
    private double distanceKm;
    private int trafficCount;

    public Road() {
    }

    public Road(
            String roadName,
            String startPoint,
            String endPoint,
            double distanceKm,
            int trafficCount) {

        this.roadName = roadName;
        this.startPoint = startPoint;
        this.endPoint = endPoint;
        this.distanceKm = distanceKm;
        this.trafficCount = trafficCount;
    }

    public String getRoadName() {
        return roadName;
    }

    public void setRoadName(String roadName) {
        this.roadName = roadName;
    }

    public String getStartPoint() {
        return startPoint;
    }

    public void setStartPoint(String startPoint) {
        this.startPoint = startPoint;
    }

    public String getEndPoint() {
        return endPoint;
    }

    public void setEndPoint(String endPoint) {
        this.endPoint = endPoint;
    }

    public double getDistanceKm() {
        return distanceKm;
    }

    public void setDistanceKm(double distanceKm) {
        this.distanceKm = distanceKm;
    }

    public int getTrafficCount() {
        return trafficCount;
    }

    public void setTrafficCount(int trafficCount) {
        this.trafficCount = trafficCount;
    }
}