package com.interviewsync.service;

import java.util.List;

import com.interviewsync.dto.QuestionRequestDTO;
import com.interviewsync.entity.Question;

public interface QuestionService {
	Question addQuestion(QuestionRequestDTO dto);
	List<Question> getAllQuestions();
}
