package com.project.health.dto;

import java.util.List;

// Top-level response for Assessment
public record AssessmentResponse(Long id, List<QuestionResponse> questions) {
	
}