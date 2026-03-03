package com.example.demo.service;

import com.example.demo.entity.User;
import com.example.demo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ServiceImpl implements ServiceInterface{

    @Autowired
    UserRepository userRepo;

    @Override
    public boolean registerUser(User user) {
        userRepo.save(user);
        return true;
    }

    @Override
    public User findEmailandPassword(String email, String password) {
        User validUser = userRepo.findByEmail(email);
        if (validUser != null && validUser.getPassword().equals(password)) {
            return validUser;
        } else {
            return null;
        }
    }
}
