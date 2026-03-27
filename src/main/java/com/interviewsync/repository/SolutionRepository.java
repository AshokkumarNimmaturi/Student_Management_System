package com.interviewsync.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.interviewsync.entity.Solution;

public interface SolutionRepository extends JpaRepository<Solution, Long> {

}
