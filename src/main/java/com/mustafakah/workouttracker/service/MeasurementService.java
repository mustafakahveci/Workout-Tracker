package com.mustafakah.workouttracker.service;

import com.mustafakah.workouttracker.model.Measurement;
import com.mustafakah.workouttracker.model.User;
import com.mustafakah.workouttracker.repository.MeasurementRepository;
import com.mustafakah.workouttracker.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class MeasurementService {

    private final MeasurementRepository measurementRepository;

    private final UserRepository userRepository;

    public Measurement createMeasurement(Measurement measurementRequest) {
        Measurement measurement = new Measurement();

        measurement.setArm(measurementRequest.getArm());
        measurement.setLeg(measurementRequest.getLeg());
        measurement.setHeight(measurementRequest.getHeight());
        measurement.setChest(measurementRequest.getChest());
        measurement.setShoulder(measurementRequest.getShoulder());
        measurement.setWaist(measurementRequest.getWaist());
        measurement.setWeight(measurementRequest.getWeight());

        //measurement.setUser(userRepository.findById(measurementRequest.getUser()));
        measurement.setCreatedTime(LocalDateTime.now());

        measurementRepository.save(measurement);
        return measurement;
    }

    public List<Measurement> getMeasurementsByUser(Long userId) {
        Optional<User> user = userRepository.findById(userId);
        if(user.isPresent()){
            return measurementRepository.findMeasurementsByUserId(userId);
        }
        else{
            return null;
        }
    }

    public Measurement updateMeasurement(Long id, Measurement measurementRequest) {
        Optional<Measurement> measurement = measurementRepository.findById(id);

        if(measurement.isPresent()){
            measurement.get().setArm(measurementRequest.getArm());
            measurement.get().setLeg(measurementRequest.getLeg());
            measurement.get().setHeight(measurementRequest.getHeight());
            measurement.get().setChest(measurementRequest.getChest());
            measurement.get().setShoulder(measurementRequest.getShoulder());
            measurement.get().setWaist(measurementRequest.getWaist());
            measurement.get().setWeight(measurementRequest.getWeight());

            measurementRepository.save(measurement.get());
            return measurement.get();
        }else {
            return null;
        }
    }
}
