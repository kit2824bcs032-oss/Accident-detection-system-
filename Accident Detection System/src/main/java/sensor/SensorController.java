package com.accidentdetection.sensor;

import com.accidentdetection.camera.CameraVerificationService;
import com.accidentdetection.dto.AccidentRequest;
import com.accidentdetection.lora.LoRaMessage;
import com.accidentdetection.lora.LoRaService;
import com.accidentdetection.service.AccidentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.LinkedHashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/sensors")
public class SensorController {

    private final AccidentDetectionService accidentDetectionService;
    private final AccidentService accidentService;
    private final TrafficService trafficService;
    private final PoliceNotificationService policeNotificationService;
    private final HospitalNotificationService hospitalNotificationService;
    private final OfflineRouteService offlineRouteService;
    private final CameraVerificationService cameraVerificationService;
    private final LoRaService loRaService;

    public SensorController(
            AccidentDetectionService accidentDetectionService,
            AccidentService accidentService,
            TrafficService trafficService,
            PoliceNotificationService policeNotificationService,
            HospitalNotificationService hospitalNotificationService,
            OfflineRouteService offlineRouteService,
            CameraVerificationService cameraVerificationService,
            LoRaService loRaService) {

        this.accidentDetectionService = accidentDetectionService;
        this.accidentService = accidentService;
        this.trafficService = trafficService;
        this.policeNotificationService = policeNotificationService;
        this.hospitalNotificationService = hospitalNotificationService;
        this.offlineRouteService = offlineRouteService;
        this.cameraVerificationService = cameraVerificationService;
        this.loRaService = loRaService;
    }

    @PostMapping
    public ResponseEntity<Map<String, Object>> receiveSensorData(
            @RequestBody SensorDataRequest request) {

        String detection =
                accidentDetectionService.detectAccident(request);

        String severity =
                accidentDetectionService.estimateSeverity(request);

        boolean accidentSuspected =
                "ACCIDENT_SUSPECTED".equals(detection);

        boolean accidentVerified =
                cameraVerificationService.verifyAccident(
                        accidentSuspected
                );

        String verificationStatus =
                cameraVerificationService.getVerificationStatus(
                        accidentVerified
                );

        boolean fireDetected = request.isFireDetected();
        boolean fogDetected = request.isFogDetected();

        String policeNotification = "Police not notified";
        String hospitalNotification = "Hospital not notified";
        String loRaNotification = "LoRa message not sent";
        String recommendedRoad = "No route recommended";

        double distanceKm = 0;
        int trafficCount = 0;
        double routeScore = 0;
        String trafficLevel = "UNKNOWN";

        if (accidentVerified) {

            String accidentId =
                    "ACC-" + System.currentTimeMillis();

            Road road =
                    offlineRouteService.recommendRoute();

            recommendedRoad = road.getRoadName();
            distanceKm = road.getDistanceKm();
            trafficCount = road.getTrafficCount();

            routeScore =
                    distanceKm + (trafficCount * 0.2);

            if (trafficCount <= 10) {
                trafficLevel = "LOW";
            } else if (trafficCount <= 25) {
                trafficLevel = "MEDIUM";
            } else {
                trafficLevel = "HIGH";
            }

            AccidentRequest accidentRequest =
                    new AccidentRequest();

            accidentRequest.setAccidentId(accidentId);
            accidentRequest.setLatitude(request.getLatitude());
            accidentRequest.setLongitude(request.getLongitude());
            accidentRequest.setSeverity(severity);
            accidentRequest.setTrafficLevel(trafficLevel);
            accidentRequest.setFireDetected(fireDetected);
            accidentRequest.setFogDetected(fogDetected);

            accidentService.createAccident(
                    accidentRequest
            );

            policeNotification =
                    policeNotificationService.notifyPolice(
                            accidentId,
                            request.getLatitude(),
                            request.getLongitude(),
                            severity
                    );

            hospitalNotification =
                    hospitalNotificationService.notifyHospital(
                            accidentId,
                            request.getLatitude(),
                            request.getLongitude(),
                            severity
                    );

            LoRaMessage loRaMessage =
                    new LoRaMessage();

            loRaMessage.setAccidentId(accidentId);
            loRaMessage.setLatitude(request.getLatitude());
            loRaMessage.setLongitude(request.getLongitude());
            loRaMessage.setSeverity(severity);
            loRaMessage.setTrafficLevel(trafficLevel);
            loRaMessage.setRecommendedRoad(recommendedRoad);
            loRaMessage.setDistanceKm(distanceKm);
            loRaMessage.setDestination("HOSPITAL");

            loRaNotification =
                    loRaService.sendMessage(
                            loRaMessage
                    );
        }

        Map<String, Object> response =
                new LinkedHashMap<>();

        response.put("detection", detection);
        response.put(
                "verificationStatus",
                verificationStatus
        );
        response.put("severity", severity);
        response.put("fireDetected", fireDetected);
        response.put("fogDetected", fogDetected);
        response.put("trafficLevel", trafficLevel);
        response.put(
                "policeNotification",
                policeNotification
        );
        response.put(
                "hospitalNotification",
                hospitalNotification
        );
        response.put(
                "loRaNotification",
                loRaNotification
        );
        response.put(
                "recommendedRoad",
                recommendedRoad
        );
        response.put("distanceKm", distanceKm);
        response.put("trafficCount", trafficCount);
        response.put("routeScore", routeScore);
        response.put("sensorData", request);

        return ResponseEntity.ok(response);
    }
}