package com.interviewsync.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.interviewsync.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {

}
