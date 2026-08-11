package com.voting.voting_system.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.voting.voting_system.service.VoteService;

@RestController
@RequestMapping("/vote")
@CrossOrigin(origins = "*")
public class VoteController {

    @Autowired
    private VoteService voteService;

    @PostMapping
    public String vote(@RequestParam Long userId,
                       @RequestParam Long candidateId){

        return voteService.castVote(userId, candidateId);
    }
}