package com.project.health.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

public record AvailabilityUpdateRequest(boolean availability, LocalDate date, LocalDateTime time) {
	
}