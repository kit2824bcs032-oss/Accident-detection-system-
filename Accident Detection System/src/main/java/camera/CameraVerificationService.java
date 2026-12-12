package com.accidentdetection.camera;

import org.springframework.stereotype.Service;

@Service
public class CameraVerificationService {

    public boolean verifyAccident(boolean accidentSuspected) {

        if (accidentSuspected) {
            return true;
        }

        return false;
    }

    public String getVerificationStatus(boolean accidentVerified) {

        if (accidentVerified) {
            return "ACCIDENT_VERIFIED";
        }

        return "ACCIDENT_NOT_VERIFIED";
    }
}