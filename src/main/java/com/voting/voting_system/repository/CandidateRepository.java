package com.voting.voting_system.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.voting.voting_system.entity.Candidate;

public interface CandidateRepository extends JpaRepository<Candidate, Long> {

	@Query("SELECT SUM(c.voteCount) FROM Candidate c")
	Integer getTotalVotes();
}