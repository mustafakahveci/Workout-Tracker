package com.mustafakah.workouttracker.model;

import com.mustafakah.workouttracker.enums.Equipment;
import com.mustafakah.workouttracker.enums.MuscleGroup;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "exercise")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Exercise {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "exercise_name", unique = true)
    private String name;

    @Column(name = "muscle_group")
    @Enumerated(EnumType.STRING)
    private MuscleGroup muscleGroup;

    @Column(name = "equipment")
    @Enumerated(EnumType.STRING)
    private Equipment equipment;

}
