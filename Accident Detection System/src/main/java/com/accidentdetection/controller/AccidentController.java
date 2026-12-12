package com.accidentdetection.controller;

import com.accidentdetection.dto.AccidentRequest;
import com.accidentdetection.model.Accident;
import com.accidentdetection.service.AccidentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/accidents")
public class AccidentController {

    private final AccidentService accidentService;

    public AccidentController(AccidentService accidentService) {
        this.accidentService = accidentService;
    }

    @PostMapping
    public ResponseEntity<Accident> createAccident(
            @RequestBody AccidentRequest request) {

        Accident accident = accidentService.createAccident(request);

        return ResponseEntity.ok(accident);
    }

    @GetMapping
    public ResponseEntity<List<Accident>> getAllAccidents() {

        return ResponseEntity.ok(
                accidentService.getAllAccidents()
        );
    }

    @GetMapping("/count")
    public ResponseEntity<Long> getAccidentCount() {

        return ResponseEntity.ok(
                accidentService.getAccidentCount()
        );
    }

    @GetMapping("/{accidentId}")
    public ResponseEntity<Accident> getAccidentById(
            @PathVariable String accidentId) {

        Accident accident =
                accidentService.getAccidentByAccidentId(accidentId);

        if (accident == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(accident);
    }

    @DeleteMapping("/{accidentId}")
    public ResponseEntity<Void> deleteAccident(
            @PathVariable String accidentId) {

        boolean deleted =
                accidentService.deleteAccident(accidentId);

        if (!deleted) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.noContent().build();
    }
}