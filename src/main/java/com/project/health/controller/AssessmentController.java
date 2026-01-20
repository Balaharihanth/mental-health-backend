package com.project.health.controller;

import java.util.List;
import java.util.stream.Collectors;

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

import com.project.health.dto.AssessmentResponse;
import com.project.health.dto.QuestionResponse;
import com.project.health.model.Assessment;
import com.project.health.model.Attempt;
import com.project.health.model.Question;
import com.project.health.service.AssessmentService;

@RestController
@RequestMapping("/assessments")
public class AssessmentController {
	
	private AssessmentService assessmentService;
	
	public AssessmentController(AssessmentService assessmentService) {
		this.assessmentService = assessmentService;
	}
	
	@PostMapping
	public ResponseEntity<Assessment> createAssessment(@RequestBody Assessment assessment) {
		return ResponseEntity.status(HttpStatus.CREATED).body(assessmentService.saveAssessment(assessment));
	}
	
//	@GetMapping
//	public ResponseEntity<List<Assessment>> getAllAssessments(){
//		return ResponseEntity.ok(assessmentService.getAllAssessments());
//	}
	
	@GetMapping
	public ResponseEntity<List<AssessmentResponse>> getAllAssessments() {
	    List<Assessment> assessments = assessmentService.getAllAssessments();
	    List<AssessmentResponse> responses = assessments.stream()
	        .map(this::toResponse)
	        .toList();
	    return ResponseEntity.ok(responses);
	}
	
    public AssessmentResponse toResponse(Assessment assessment) {
    	List<QuestionResponse> questions = assessment.getQuestions().stream()
    		    .map(q -> new QuestionResponse(q.getId(), q.getQns(), q.getOptions()))
    		    .collect(Collectors.toList());
        return new AssessmentResponse(assessment.getId(), questions);
    }
	
	
	@GetMapping("{id}")
	public ResponseEntity<Assessment> getSpecificAssessment(@PathVariable Long id){
		return ResponseEntity.ok(assessmentService.getAssessmentById(id));
	}
	
	@PutMapping("{id}")
	public ResponseEntity<Assessment> updateAssessment(@PathVariable Long id, @RequestBody Assessment assessment){
		return ResponseEntity.ok(assessmentService.updateAssessment(id, assessment));
	}
	
	@DeleteMapping("{id}")
	public ResponseEntity<Void> deleteAssessment(@PathVariable Long id){
		assessmentService.deleteAssessment(id);
		return ResponseEntity.noContent().build();
	}
	
	// Add Question
    @PostMapping("/{id}/questions")
    public ResponseEntity<Assessment> addQuestion(@PathVariable Long id,@RequestBody Question question) {
        return ResponseEntity.ok(assessmentService.addQuestion(id, question));
    }

    //getByAttempt
    @GetMapping("/{id}/attempts")
    public ResponseEntity<List<Attempt>> getAssessmentAttempts(@PathVariable Long id) {
        Assessment assessment = assessmentService.getAssessmentById(id); 
        return ResponseEntity.ok(assessment.getAttempts()); 
    }

}

