package com.accidentdetection.sensor;

import org.springframework.stereotype.Service;

@Service
public class HospitalNotificationService {

    public String notifyHospital(
            String accidentId,
            double latitude,
            double longitude,
            String severity) {

        return "Hospital notified for accident " + accidentId
                + " at location " + latitude + ", " + longitude
                + " with severity " + severity;
    }
}