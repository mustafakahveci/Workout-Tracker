package com.mustafakah.workouttracker.controller;

import com.mustafakah.workouttracker.model.User;
import com.mustafakah.workouttracker.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
public class UserController {

    @Autowired
    private final UserService userService;

    @GetMapping("/{id}")
    public User getByUserId(@PathVariable Long id){
        return userService.getByUserId(id);
    }

    @PostMapping
    public User createUser(@RequestBody User user){
        return userService.createUser(user);
    }


}
