package com.project.health.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class AnswerNotFoundException extends RuntimeException{
	
	private static final long serialVersionUID = 1L;

	public AnswerNotFoundException(Long id) {
		super("Answer not found with this id : "+id);
	}
}
