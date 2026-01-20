package com.project.health.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.project.health.exception.AnswerNotFoundException;
import com.project.health.exception.QuestionNotFoundException;
import com.project.health.model.Answer;
import com.project.health.model.Attempt;
import com.project.health.model.Question;
import com.project.health.repository.AnswerRepository;
import com.project.health.repository.AttemptRepository;
import com.project.health.repository.QuestionRepository;

@Service
public class AnswerService {
	
	private AnswerRepository answerRepo;
	
	private QuestionRepository questionRepository;
	
	private AttemptRepository attemptRepository;
	
	public AnswerService(AnswerRepository answerRepo, QuestionRepository questionRepository, AttemptRepository attemptRepository) {
		this.answerRepo = answerRepo;
		this.questionRepository = questionRepository;
		this.attemptRepository = attemptRepository;
	}
	
	//getAll
	public List<Answer> getAllAnswers(){
		return answerRepo.findAll();
	}
	
	//getById
	public Answer getAnswerById(Long id) {
		return answerRepo.findById(id).orElseThrow(()->new AnswerNotFoundException(id));
	}
	
	//create
	public Answer createAnswer(Answer answer) {
	    Question question = questionRepository.findById(answer.getQuestion().getId())
	            .orElseThrow(() -> new QuestionNotFoundException(answer.getQuestion().getId()));

	    Attempt attempt = attemptRepository.findById(answer.getAttempt().getId())
	            .orElseThrow(() -> new RuntimeException("Attempt not found"));

	    if (!question.getAssessment().getId().equals(attempt.getAssessment().getId())) {
	        throw new RuntimeException("Question does not belong to the same assessment as the attempt");
	    }

	    // Prevent duplicate answer for same attempt/question
	    if (answerRepo.existsByAttemptIdAndQuestionId(attempt.getId(), question.getId())) {
	        throw new RuntimeException("Answer already exists for this attempt and question");
	    }

	    answer.setQuestion(question);
	    answer.setAttempt(attempt);
	    answer.setSelectedOption(answer.getSelectedOption());
	    answer.setScore(Long.valueOf(answer.getSelectedOption().getValue()));
	    return answerRepo.save(answer);
	}
	
	//update
	public Answer updateAnswer(Long id, Answer answer) {
		Answer found = getAnswerById(id);
		if(answer.getSelectedOption()!=null) {
			found.setSelectedOption(answer.getSelectedOption());
		}
		if (answer.getScore() != null) {
		    found.setScore(answer.getScore());
		}
		if (answer.getQuestion() != null && !answer.getQuestion().equals(found.getQuestion())) {
	        throw new IllegalArgumentException("Cannot change the question of an existing answer");
	    }
		if(answer.getAttempt()!=null && !answer.getAttempt().equals(found.getAttempt())) {
			throw new IllegalArgumentException("Cannot change the attempt of an existing answer");
		}
		return answerRepo.save(found);
	}
	
	//delete
	public void deleteAnswer(Long id) {
	    Answer found = getAnswerById(id);
	    answerRepo.delete(found);
	}
	
	//getAnswersByAttempt
	public List<Answer> getAnswersByAttempt(Long attemptId) {
        return answerRepo.findByAttemptId(attemptId);
    }
	
}

