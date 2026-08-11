package com.voting.voting_system.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.voting.voting_system.entity.Admin;
import com.voting.voting_system.entity.Candidate;
import com.voting.voting_system.repository.AdminRepository;
import com.voting.voting_system.repository.CandidateRepository;
import com.voting.voting_system.repository.UserRepository;
@RestController
@RequestMapping("/admin")
@CrossOrigin(origins = "*")
public class AdminController {

@Autowired
UserRepository userRepository;

@Autowired
CandidateRepository candidateRepository;

@Autowired
AdminRepository adminRepository;

/* ADMIN LOGIN */
@PostMapping("/login")
public Admin login(@RequestParam String username,@RequestParam String password){

    Admin admin = adminRepository.findByUsername(username);

    if(admin != null && admin.getPassword().equals(password)){
        return admin;
    }

    return null;
}

/* TOTAL VOTERS */
@GetMapping("/total-voters")
public long totalVoters(){
    return userRepository.count();
}

/* TOTAL VOTES */
@GetMapping("/total-votes")
public Integer totalVotes(){
    return candidateRepository.getTotalVotes();
}

/* CANDIDATE RESULTS */
@GetMapping("/results")
public List<Candidate> results(){
    return candidateRepository.findAll();
}

}