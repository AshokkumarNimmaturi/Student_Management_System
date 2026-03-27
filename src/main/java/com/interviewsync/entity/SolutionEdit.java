package com.interviewsync.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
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
@Table(name = "solutions_edit")
public class SolutionEdit {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(columnDefinition = "TEXT")
	private String oldCode;
	@Column(columnDefinition = "TEXT")

	private String newCode;
	@Column(columnDefinition = "TEXT")

	private String reason;

	private String status; // PENDING/APPROVED/REJECTED

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "solution_id")
	private Solution solution; // One Solution can have many different SolutionEdit entries (representing a
								// timeline of changes).

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "edited_by")
	private User editedBy; // One User can propose many different edits across the site.

	private LocalDateTime editedAt = LocalDateTime.now();
}
