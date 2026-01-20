package com.project.health.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.project.health.dto.AttemptCreateRequest;
import com.project.health.dto.AttemptResponse;
import com.project.health.model.Attempt;
import com.project.health.service.AttemptService;

@RestController
@RequestMapping("/attempts")
public class AttemptController {
	
	private AttemptService attemptService;
	
	public AttemptController(AttemptService attemptService) {
		this.attemptService = attemptService;
	}
	
	@PostMapping("/user/{userId}/assessment/{assessmentId}")
	public ResponseEntity<AttemptResponse> createAttempt(
	        @PathVariable Long userId,
	        @PathVariable Long assessmentId,
	        @RequestBody AttemptCreateRequest attemptRequest) {

	    AttemptResponse attemptResponse = attemptService.createAttempt(userId, assessmentId, attemptRequest);
	    return ResponseEntity.status(HttpStatus.CREATED).body(attemptResponse);
	}
	
	@GetMapping("/user/{userId}")
	public ResponseEntity<List<Attempt>> getAttemptsByUser(@PathVariable("userId") Long userId){
		return ResponseEntity.ok(attemptService.getAttemptsByUser(userId));
	}
	
	@GetMapping("/assessment/{assessmentId}")
	public ResponseEntity<List<Attempt>> getAttemptsByAssessment(@PathVariable Long assessmentId){
		return ResponseEntity.ok(attemptService.getAttemptsByAssessment(assessmentId));
	}
	
	@GetMapping("/{attemptId}")
	public ResponseEntity<Attempt> getAttemptById(@PathVariable Long attemptId){
		return ResponseEntity.ok(attemptService.getAttemptById(attemptId));
	}
	
}

