package com.voting.voting_system.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.voting.voting_system.entity.Admin;
import com.voting.voting_system.repository.AdminRepository;

@Service
public class AdminService {

@Autowired
AdminRepository adminRepository;

public Admin login(String username,String password){

Admin admin = adminRepository.findByUsername(username);

if(admin != null && admin.getPassword().equals(password)){
    return admin;
}

return null;

}

}