package com.voting.voting_system.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.voting.voting_system.entity.Vote;

public interface VoteRepository extends JpaRepository<Vote, Long> {

}