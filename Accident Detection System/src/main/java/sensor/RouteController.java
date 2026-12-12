package com.accidentdetection.sensor;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/routes")
public class RouteController {

    @PostMapping("/recommend")
    public ResponseEntity<Map<String, Object>> recommendRoute(
            @RequestBody RouteRequest request) {

        double road1Score =
                request.getRoad1Distance() + (request.getRoad1Traffic() * 0.2);

        double road2Score =
                request.getRoad2Distance() + (request.getRoad2Traffic() * 0.2);

        double road3Score =
                request.getRoad3Distance() + (request.getRoad3Traffic() * 0.2);

        String recommendedRoad;
        double lowestScore;
        int trafficCount;
        double distance;

        if (road1Score <= road2Score && road1Score <= road3Score) {

            recommendedRoad = "ROAD 1";
            lowestScore = road1Score;
            trafficCount = request.getRoad1Traffic();
            distance = request.getRoad1Distance();

        } else if (road2Score <= road1Score && road2Score <= road3Score) {

            recommendedRoad = "ROAD 2";
            lowestScore = road2Score;
            trafficCount = request.getRoad2Traffic();
            distance = request.getRoad2Distance();

        } else {

            recommendedRoad = "ROAD 3";
            lowestScore = road3Score;
            trafficCount = request.getRoad3Traffic();
            distance = request.getRoad3Distance();
        }

        String trafficLevel;

        if (trafficCount <= 10) {
            trafficLevel = "LOW";
        } else if (trafficCount <= 25) {
            trafficLevel = "MEDIUM";
        } else {
            trafficLevel = "HIGH";
        }

        return ResponseEntity.ok(
                Map.of(
                        "recommendedRoad", recommendedRoad,
                        "trafficCount", trafficCount,
                        "distanceKm", distance,
                        "routeScore", lowestScore,
                        "trafficLevel", trafficLevel,
                        "message", "Route selected using traffic and distance"
                )
        );
    }
}