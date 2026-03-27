package com.interviewsync.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "solutions")
public class Solution {

	private Long id;

	@Column(columnDefinition = "TEXT")
	private String code;

	@Column(columnDefinition = "TEXT")
	private String explanation;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "question_id")
	private Question question; // "Many different Solutions can belong to the same single Question."

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "author_id")
	private User author; // Many different Solution entries can be written by One single User.

	private LocalDateTime createdAt = LocalDateTime.now();
}
