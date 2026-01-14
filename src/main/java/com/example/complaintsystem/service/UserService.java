package com.example.complaintsystem.service;

import com.example.complaintsystem.model.User;

public interface UserService {

    User login(String email, String password);
}
