package com.accidentdetection.power;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.LinkedHashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/power")
public class PowerController {

    private final PowerService powerService;

    private PowerData latestPowerData;

    public PowerController(PowerService powerService) {
        this.powerService = powerService;
    }

    @PostMapping
    public ResponseEntity<Map<String, Object>> receivePowerData(
            @RequestBody PowerData powerData) {

        latestPowerData = powerData;

        String powerStatus =
                powerService.getPowerStatus(powerData);

        String solarStatus =
                powerService.getSolarStatus(powerData);

        Map<String, Object> response =
                new LinkedHashMap<>();

        response.put("solarVoltage",
                powerData.getSolarVoltage());

        response.put("batteryVoltage",
                powerData.getBatteryVoltage());

        response.put("batteryPercentage",
                powerData.getBatteryPercentage());

        response.put("charging",
                powerData.isCharging());

        response.put("solarStatus",
                solarStatus);

        response.put("powerStatus",
                powerStatus);

        response.put("message",
                "Power data received successfully");

        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<Map<String, Object>> getPowerStatus() {

        if (latestPowerData == null) {

            return ResponseEntity.ok(
                    Map.of(
                            "message",
                            "No power data received yet"
                    )
            );
        }

        String powerStatus =
                powerService.getPowerStatus(
                        latestPowerData
                );

        String solarStatus =
                powerService.getSolarStatus(
                        latestPowerData
                );

        Map<String, Object> response =
                new LinkedHashMap<>();

        response.put("solarVoltage",
                latestPowerData.getSolarVoltage());

        response.put("batteryVoltage",
                latestPowerData.getBatteryVoltage());

        response.put("batteryPercentage",
                latestPowerData.getBatteryPercentage());

        response.put("charging",
                latestPowerData.isCharging());

        response.put("solarStatus",
                solarStatus);

        response.put("powerStatus",
                powerStatus);

        return ResponseEntity.ok(response);
    }
}