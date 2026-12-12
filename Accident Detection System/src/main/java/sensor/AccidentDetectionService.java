package com.accidentdetection.sensor;

import org.springframework.stereotype.Service;

@Service
public class AccidentDetectionService {

    public String detectAccident(SensorDataRequest request) {

        boolean highAcceleration =
                Math.abs(request.getAccelerationX()) > 5 ||
                        Math.abs(request.getAccelerationY()) > 5 ||
                        Math.abs(request.getAccelerationZ() - 9.8) > 5;

        boolean highTilt = request.getTilt() > 45;

        boolean strongVibration = request.isVibrationDetected();

        if ((highAcceleration && strongVibration) ||
                (highTilt && strongVibration)) {

            return "ACCIDENT_SUSPECTED";
        }

        return "NO_ACCIDENT";
    }

    public String estimateSeverity(SensorDataRequest request) {

        double acceleration =
                Math.max(
                        Math.abs(request.getAccelerationX()),
                        Math.max(
                                Math.abs(request.getAccelerationY()),
                                Math.abs(request.getAccelerationZ() - 9.8)
                        )
                );

        double tilt = request.getTilt();

        if (acceleration > 10 || tilt > 70) {
            return "SEVERE";
        }

        if (acceleration > 7 || tilt > 50) {
            return "MODERATE";
        }

        return "MINOR";
    }
}