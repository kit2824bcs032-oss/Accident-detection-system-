package com.accidentdetection.sensor;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/esp32")
public class Esp32Controller {

    private final AccidentDetectionService accidentDetectionService;
    private final SensorController sensorController;

    public Esp32Controller(
            AccidentDetectionService accidentDetectionService,
            SensorController sensorController) {

        this.accidentDetectionService = accidentDetectionService;
        this.sensorController = sensorController;
    }

    @PostMapping("/sensor-data")
    public ResponseEntity<Map<String, Object>> receiveSensorData(
            @RequestBody SensorDataRequest request) {

        return sensorController.receiveSensorData(request);
    }
}