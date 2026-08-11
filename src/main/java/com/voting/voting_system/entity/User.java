package com.voting.voting_system.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class User {

@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;


@Column(nullable = false)
private String fullname;

private String voterId;

@Column(unique = true)
private String email;

private String password;

private boolean hasVoted;

public User() {}

// getters and setters

public Long getId() {
    return id;
}

public void setId(Long id) {
    this.id = id;
}

public String getFullname() {
    return fullname;
}

public void setFullname(String fullname) {
    this.fullname = fullname;
}

public String getVoterId() {
    return voterId;
}

public void setVoterId(String voterId) {
    this.voterId = voterId;
}

public String getEmail() {
    return email;
}

public void setEmail(String email) {
    this.email = email;
}

public String getPassword() {
    return password;
}

public void setPassword(String password) {
    this.password = password;
}

public boolean isHasVoted() {
    return hasVoted;
}

public void setHasVoted(boolean hasVoted) {
    this.hasVoted = hasVoted;
}

}