package com.project.health.controller;



import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.project.health.model.Question;
import com.project.health.service.QuestionService;


@RestController
@RequestMapping("/questions")
public class QuestionController {
	
	private QuestionService questionService;
	
	public QuestionController(QuestionService questionService) {
		this.questionService = questionService;
	}
	
	@PostMapping
	public ResponseEntity<Question> createQuestion(@RequestBody Question question){
		return ResponseEntity.status(HttpStatus.CREATED).body(questionService.createQuestion(question));
	}
	
	@GetMapping
	public ResponseEntity<List<Question>> getAllQuestion(){
		return ResponseEntity.ok(questionService.getAllQuestions());
	}
	
	@GetMapping("{id}")
	public ResponseEntity<Question> getSpecificQuestion(@PathVariable Long id){
		return ResponseEntity.ok(questionService.getQuestionById(id));
	}
	
	@PutMapping("{id}")
	public ResponseEntity<Question> updateQuestion(@PathVariable Long id, @RequestBody Question question){
		return ResponseEntity.ok(questionService.updateQuestion(id, question));
	}
	
	@DeleteMapping("{id}")
	public ResponseEntity<Void> deleteQuestion(@PathVariable Long id){
		questionService.deleteQuestion(id);
		return ResponseEntity.noContent().build();
	}
}