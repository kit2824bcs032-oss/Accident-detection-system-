package com.accidentdetection.repository;

import com.accidentdetection.model.Accident;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface AccidentRepository extends JpaRepository<Accident, Long> {

    Optional<Accident> findFirstByAccidentIdOrderByIdAsc(String accidentId);

    List<Accident> findAllByAccidentId(String accidentId);

    void deleteAllByAccidentId(String accidentId);
}