package com.tu_paquete.service;

import com.tu_paquete.model.User;
import com.tu_paquete.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class UserService {
    private final UserRepository userRepository;

    @Autowired
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public Optional<User> getUserById(Long id) {
        return userRepository.findById(id);
    }

    public List<String> getUserNames() {
        return userRepository.findAll().stream()
                .map(User::getName)
                .filter(name -> name.startsWith("A"))
                .collect(Collectors.toList());
    }
}