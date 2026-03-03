package com.example.demo.service;

import com.example.demo.entity.User;

public interface ServiceInterface {
    public boolean registerUser(User user);
    public User findEmailandPassword(String email,String password);
}
