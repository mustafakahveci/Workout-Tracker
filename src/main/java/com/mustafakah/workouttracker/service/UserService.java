package com.mustafakah.workouttracker.service;

import com.mustafakah.workouttracker.model.User;
import com.mustafakah.workouttracker.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public User getByUserId(Long id) {
        Optional<User> optionalUser = userRepository.findById(id);
        if(optionalUser.isPresent()){
            return optionalUser.get();
        }
        return null;
    }

    public User createUser(User userRequest) {
        User user = new User();
        user.setBirthDate(userRequest.getBirthDate());
        user.setMail(userRequest.getMail());
        user.setSurname(userRequest.getSurname());
        user.setUsername(userRequest.getUsername());
        user.setName(userRequest.getName());
        user.setPassword(userRequest.getPassword());

        userRepository.save(user);
        return user;
    }
}
