package org.project.fitness.service;

import org.project.fitness.model.User;
import org.project.fitness.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepository;
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }
    public User register(User user) {
        return userRepository.save(user);
    }
}
