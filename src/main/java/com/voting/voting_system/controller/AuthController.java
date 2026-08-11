package com.voting.voting_system.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.voting.voting_system.entity.User;
import com.voting.voting_system.entity.VoterId;
import com.voting.voting_system.repository.VoterIdRepository; // ✅ IMPORT
import com.voting.voting_system.service.UserService;

@RestController
@RequestMapping("/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    @Autowired
    private UserService userService;

    @Autowired
    private VoterIdRepository voterIdRepository; // ✅ ADD THIS

    @PostMapping("/register")
    public String register(@RequestBody User user){

        VoterId voter = voterIdRepository.findByVoterId(user.getVoterId());

        if(voter == null){
            return "Invalid Voter ID";
        }

        if(voter.isUsed()){
            return "Voter ID already used";
        }

        voter.setUsed(true);
        voterIdRepository.save(voter);

        userService.saveUser(user);

        return "Registration successful";
    }

    @PostMapping("/login")
    public User login(@RequestParam String email,
                      @RequestParam String password) {

        return userService.login(email, password);

    }

}