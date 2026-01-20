package com.project.health.dto;

import java.util.List;

import com.project.health.myEnums.Option;

// Response for Question inside an Assessment
public record QuestionResponse(Long id, String qns, List<Option> options){
	
}