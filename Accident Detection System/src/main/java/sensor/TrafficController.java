package com.accidentdetection.sensor;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/traffic")
public class TrafficController {

    private final TrafficService trafficService;

    public TrafficController(TrafficService trafficService) {
        this.trafficService = trafficService;
    }

    @PostMapping
    public ResponseEntity<Map<String, Object>> receiveTrafficData(
            @RequestBody TrafficDataRequest request) {

        trafficService.updateTraffic(request.getVehicleCount());

        return ResponseEntity.ok(
                Map.of(
                        "vehicleCount",
                        trafficService.getLatestVehicleCount(),
                        "trafficLevel",
                        trafficService.getLatestTrafficLevel(),
                        "message",
                        "Traffic data updated successfully"
                )
        );
    }

    @GetMapping
    public ResponseEntity<Map<String, Object>> getTrafficData() {

        return ResponseEntity.ok(
                Map.of(
                        "vehicleCount",
                        trafficService.getLatestVehicleCount(),
                        "trafficLevel",
                        trafficService.getLatestTrafficLevel()
                )
        );
    }
}