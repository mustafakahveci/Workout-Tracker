package com.mustafakah.workouttracker.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.Date;

@Entity
@Table(name = "measurement")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Measurement {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "created_time")
    private LocalDateTime CreatedTime;

    private int weight;

    private int height;

    private int arm;

    private int chest;

    private int shoulder;

    private int waist;

    private int leg;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;
}
