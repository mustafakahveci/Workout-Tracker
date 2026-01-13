package com.mustafakah.workouttracker.repository;

import com.mustafakah.workouttracker.model.Measurement;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MeasurementRepository extends JpaRepository<Measurement,Long> {
    List<Measurement> findMeasurementsByUserId(Long userId);
}
