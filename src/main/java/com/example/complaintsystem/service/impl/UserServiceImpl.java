package com.example.complaintsystem.service.impl;

import com.example.complaintsystem.model.User;
import com.example.complaintsystem.repository.UserRepository;
import com.example.complaintsystem.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    @Override
    public User login(String email, String password) {
        return userRepository.findByEmailAndPassword(email, password);
    }
}
