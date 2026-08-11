package com.voting.voting_system.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.voting.voting_system.entity.Admin;

public interface AdminRepository extends JpaRepository<Admin, Long>{

Admin findByUsername(String username);

}
