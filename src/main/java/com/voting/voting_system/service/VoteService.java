package com.voting.voting_system.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.voting.voting_system.entity.*;
import com.voting.voting_system.repository.*;

@Service
public class VoteService {

    @Autowired
    private VoteRepository voteRepository;

    @Autowired
    private CandidateRepository candidateRepository;

    @Autowired
    private UserRepository userRepository;

    public String castVote(Long userId, Long candidateId) {

        User user = userRepository.findById(userId).orElse(null);

        if(user == null){
            return "User not found";
        }

        if(user.isHasVoted()){
            return "User already voted";
        }

        Candidate candidate = candidateRepository.findById(candidateId).orElse(null);

        if(candidate == null){
            return "Candidate not found";
        }

        candidate.setVoteCount(candidate.getVoteCount() + 1);
        candidateRepository.save(candidate);

        Vote vote = new Vote();
        vote.setUserId(userId);
        vote.setCandidateId(candidateId);

        voteRepository.save(vote);

        user.setHasVoted(true);
        userRepository.save(user);

        return "Vote cast successfully";
    }
}