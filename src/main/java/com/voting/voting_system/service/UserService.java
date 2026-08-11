package com.voting.voting_system.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.voting.voting_system.entity.User;
import com.voting.voting_system.repository.UserRepository;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    // SAVE USER (used in registration)
    public void saveUser(User user){
        userRepository.save(user);
    }

    // LOGIN
    public User login(String email, String password){

        User user = userRepository.findByEmail(email);

        if(user != null && user.getPassword().equals(password)){
            return user;
        }

        return null;
    }
}