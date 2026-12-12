package com.accidentdetection.sensor;

public class RouteRequest {

    private int road1Traffic;
    private int road2Traffic;
    private int road3Traffic;

    private double road1Distance;
    private double road2Distance;
    private double road3Distance;

    public int getRoad1Traffic() {
        return road1Traffic;
    }

    public void setRoad1Traffic(int road1Traffic) {
        this.road1Traffic = road1Traffic;
    }

    public int getRoad2Traffic() {
        return road2Traffic;
    }

    public void setRoad2Traffic(int road2Traffic) {
        this.road2Traffic = road2Traffic;
    }

    public int getRoad3Traffic() {
        return road3Traffic;
    }

    public void setRoad3Traffic(int road3Traffic) {
        this.road3Traffic = road3Traffic;
    }

    public double getRoad1Distance() {
        return road1Distance;
    }

    public void setRoad1Distance(double road1Distance) {
        this.road1Distance = road1Distance;
    }

    public double getRoad2Distance() {
        return road2Distance;
    }

    public void setRoad2Distance(double road2Distance) {
        this.road2Distance = road2Distance;
    }

    public double getRoad3Distance() {
        return road3Distance;
    }

    public void setRoad3Distance(double road3Distance) {
        this.road3Distance = road3Distance;
    }
}