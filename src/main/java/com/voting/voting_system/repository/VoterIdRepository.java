package com.voting.voting_system.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.voting.voting_system.entity.VoterId;

public interface VoterIdRepository extends JpaRepository<VoterId, Long> {

    VoterId findByVoterId(String voterId);

}