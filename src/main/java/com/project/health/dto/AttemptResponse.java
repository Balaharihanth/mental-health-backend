package com.project.health.dto;

import com.project.health.myEnums.Risk;
import java.util.List;

public record AttemptResponse(Long attemptId, Long userId, Long assessmentId, Long totalScore, Risk riskLevel, List<AnswerItem> answers, RecommendationItem recommendation){
	
}
