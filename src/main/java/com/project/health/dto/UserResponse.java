package com.project.health.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

import com.project.health.myEnums.Role;

public record UserResponse(Long id, String userName, String email, Role role, String firstName, String lastName,LocalDate dateOfBirth, String gender, LocalDateTime createdAt, LocalDateTime updatedAt){
	
}