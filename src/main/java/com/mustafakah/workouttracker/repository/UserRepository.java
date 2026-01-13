package com.mustafakah.workouttracker.repository;

import com.mustafakah.workouttracker.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}
