package com.interviewsync.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.interviewsync.entity.Comment;

public interface CommentRepository extends JpaRepository<Comment, Long> {

}
