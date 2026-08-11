package com.voting.voting_system.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.voting.voting_system.entity.Candidate;
import com.voting.voting_system.repository.CandidateRepository;

@Service
public class CandidateService {

    @Autowired
    private CandidateRepository candidateRepository;

    public List<Candidate> getAllCandidates(){
        return candidateRepository.findAll();
    }
    public List<Candidate> getResults() {
        return candidateRepository.findAll();
    }
}