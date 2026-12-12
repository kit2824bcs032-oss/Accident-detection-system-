package com.accidentdetection.service;

import com.accidentdetection.dto.AccidentRequest;
import com.accidentdetection.model.Accident;
import com.accidentdetection.repository.AccidentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class AccidentService {

    private final AccidentRepository accidentRepository;

    public AccidentService(AccidentRepository accidentRepository) {
        this.accidentRepository = accidentRepository;
    }

    public Accident createAccident(AccidentRequest request) {

        Accident accident = new Accident();

        accident.setAccidentId(request.getAccidentId());
        accident.setLatitude(request.getLatitude());
        accident.setLongitude(request.getLongitude());
        accident.setSeverity(request.getSeverity());
        accident.setTrafficLevel(request.getTrafficLevel());
        accident.setFireDetected(request.isFireDetected());
        accident.setFogDetected(request.isFogDetected());
        accident.setStatus("CONFIRMED");
        accident.setTimestamp(LocalDateTime.now());

        return accidentRepository.save(accident);
    }

    public List<Accident> getAllAccidents() {
        return accidentRepository.findAll();
    }

    public long getAccidentCount() {
        return accidentRepository.count();
    }

    public Accident getAccidentByAccidentId(String accidentId) {

        return accidentRepository
                .findFirstByAccidentIdOrderByIdAsc(accidentId)
                .orElse(null);
    }

    @Transactional
    public boolean deleteAccident(String accidentId) {

        List<Accident> accidents =
                accidentRepository.findAllByAccidentId(accidentId);

        if (accidents.isEmpty()) {
            return false;
        }

        accidentRepository.deleteAllByAccidentId(accidentId);

        return true;
    }
}