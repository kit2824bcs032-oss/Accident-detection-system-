package com.accidentdetection.sensor;

import org.springframework.stereotype.Service;

@Service
public class PoliceNotificationService {

    public String notifyPolice(
            String accidentId,
            double latitude,
            double longitude,
            String severity) {

        return "Police notified for accident " + accidentId
                + " at location " + latitude + ", " + longitude
                + " with severity " + severity;
    }
}