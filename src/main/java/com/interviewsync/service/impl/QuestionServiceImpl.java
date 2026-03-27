package com.interviewsync.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import com.interviewsync.dto.QuestionRequestDTO;
import com.interviewsync.entity.Question;
import com.interviewsync.entity.User;
import com.interviewsync.repository.QuestionRepository;
import com.interviewsync.repository.UserRepository;
import com.interviewsync.service.QuestionService;

public class QuestionServiceImpl implements QuestionService {

	@Autowired
	private QuestionRepository questionRepo;

	@Autowired
	private UserRepository userRepo;

	@Override
	public Question addQuestion(QuestionRequestDTO dto) {
		User admin = userRepo.findById(dto.adminId).orElseThrow();
		Question q = new Question();
		q.setTitle(dto.title);
		q.setDescription(dto.description);
		q.setTopic(dto.topic);
		q.setDifficulty(dto.difficulty);
		q.setInterviewSource(dto.interviewSource);
		q.setCreatedBy(admin);
		Question save = questionRepo.save(q);

		return save;
	}

	@Override
	public List<Question> getAllQuestions() {
		questionRepo.findAll();
		return null;
	}

}
