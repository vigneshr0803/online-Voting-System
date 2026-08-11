package com.voting.voting_system.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.voting.voting_system.entity.Candidate;
import com.voting.voting_system.service.CandidateService;

@RestController
@RequestMapping("/candidates")
@CrossOrigin(origins = "*")
public class CandidateController {

    @Autowired
    private CandidateService candidateService;

    @GetMapping
    public List<Candidate> getCandidates(){
        return candidateService.getAllCandidates();
    }
    @GetMapping("/results")
    public List<Candidate> getResults(){
        return candidateService.getResults();
    }
}