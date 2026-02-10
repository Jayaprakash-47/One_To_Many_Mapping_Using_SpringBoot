package com.example.One_To_Many.service;

import com.example.One_To_Many.entity.User;
import com.example.One_To_Many.repository.UserRepo;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    private final UserRepo userRepo;
    
    public UserService(UserRepo userRepo) {
        this.userRepo = userRepo;
    }
    
    public User saveUser(User user) {
        return userRepo.save(user);
    }
}
