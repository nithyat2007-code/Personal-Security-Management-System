package com.examly.springapp.service;


import java.util.List;

import org.springframework.stereotype.Service;

import com.examly.springapp.model.User;
@Service
public interface UserService {
    User addUser(User user);
    List<User> getAllUsers();
    User getUserById(Long id);
    User updateUser(Long id,User user);
    void deleteById(Long id);
}