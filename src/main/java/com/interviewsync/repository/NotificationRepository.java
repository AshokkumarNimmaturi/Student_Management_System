package com.interviewsync.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.interviewsync.entity.Notification;

public interface NotificationRepository extends JpaRepository<Notification, Long> {

}
