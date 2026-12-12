package com.accidentdetection.sensor;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/offline-routes")
public class OfflineRouteController {

    private final OfflineRouteService offlineRouteService;

    public OfflineRouteController(
            OfflineRouteService offlineRouteService) {

        this.offlineRouteService = offlineRouteService;
    }

    @GetMapping("/network")
    public ResponseEntity<?> getRoadNetwork() {

        return ResponseEntity.ok(
                offlineRouteService.getRoadNetwork()
        );
    }

    @GetMapping("/recommend")
    public ResponseEntity<Map<String, Object>> recommendRoute() {

        Road road =
                offlineRouteService.recommendRoute();

        double routeScore =
                road.getDistanceKm()
                        + (road.getTrafficCount() * 0.2);

        String trafficLevel;

        if (road.getTrafficCount() <= 10) {
            trafficLevel = "LOW";
        } else if (road.getTrafficCount() <= 25) {
            trafficLevel = "MEDIUM";
        } else {
            trafficLevel = "HIGH";
        }

        return ResponseEntity.ok(
                Map.of(
                        "recommendedRoad",
                        road.getRoadName(),
                        "startPoint",
                        road.getStartPoint(),
                        "endPoint",
                        road.getEndPoint(),
                        "distanceKm",
                        road.getDistanceKm(),
                        "trafficCount",
                        road.getTrafficCount(),
                        "trafficLevel",
                        trafficLevel,
                        "routeScore",
                        routeScore,
                        "message",
                        "Offline route selected using local road network"
                )
        );
    }
}