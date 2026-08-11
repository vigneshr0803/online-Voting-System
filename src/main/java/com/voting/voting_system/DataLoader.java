package com.voting.voting_system;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.beans.factory.annotation.Autowired;

import com.voting.voting_system.entity.Admin;
import com.voting.voting_system.repository.AdminRepository;

@Component
public class DataLoader implements CommandLineRunner {


@Autowired
private AdminRepository adminRepository;

@Override
public void run(String... args) throws Exception {

    // Admin 1
    if(adminRepository.findByUsername("ADMIN101") == null){
        Admin admin1 = new Admin();
        admin1.setUsername("ADMIN101");
        admin1.setPassword("admin@123");
        adminRepository.save(admin1);
    }

    // Admin 2
    if(adminRepository.findByUsername("ADMIN102") == null){
        Admin admin2 = new Admin();
        admin2.setUsername("ADMIN102");
        admin2.setPassword("admin@123");
        adminRepository.save(admin2);
    }

    // Admin 3
    if(adminRepository.findByUsername("ADMIN103") == null){
        Admin admin3 = new Admin();
        admin3.setUsername("ADMIN103");
        admin3.setPassword("admin@123");
        adminRepository.save(admin3);
    }

    System.out.println("Admins inserted successfully");
}


}
