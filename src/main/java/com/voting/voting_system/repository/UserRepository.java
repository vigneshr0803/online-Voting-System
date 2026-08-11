package com.voting.voting_system.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.voting.voting_system.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {

    User findByEmail(String email);

}