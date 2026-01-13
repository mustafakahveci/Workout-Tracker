package com.mustafakah.workouttracker.controller;

import com.mustafakah.workouttracker.model.Measurement;
import com.mustafakah.workouttracker.service.MeasurementService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/measurement")
public class MeasurementController {

    private final MeasurementService measurementService;

    @PostMapping
    public Measurement createMeasurement(@RequestBody Measurement measurement){
        return measurementService.createMeasurement(measurement);
    }

    @GetMapping("/user/{user_id}")
    public List<Measurement> getMeasurementsByUser(@PathVariable Long user_id){
        return measurementService.getMeasurementsByUser(user_id);
    }

    @PutMapping("/{id}")
    public Measurement updateMeasurement(@PathVariable Long id, @RequestBody Measurement measurement){
        return measurementService.updateMeasurement(id,measurement);
    }
}
