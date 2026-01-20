package com.project.health.model;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.PrePersist;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
//@JsonIdentityInfo(generator = ObjectIdGenerators.PropertyGenerator.class, property = "id")
public class Doctor {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	
	private String name;
	
	private Boolean availability = true;
	
	private LocalDate availableDate;
	
	private LocalDateTime availableTime;
	
    @OneToOne
    @JoinColumn(name = "user_id")
    @JsonManagedReference("user-doctor")
    private User user;
	
	@PrePersist
    protected void onCreate() {
        if (availableDate == null) {
            availableDate = LocalDate.now();
        }
        if (availableTime == null) {
            availableTime = LocalDateTime.now();
        }
        if (availability == null) {
            availability = true;
        }
    }
	
	@OneToMany(mappedBy="doctor", cascade=CascadeType.ALL, orphanRemoval = true)
	private List<Recommendation> recommendations = new ArrayList<>();            
	
	public void addRecommendation(Recommendation recommendation) {
        recommendations.add(recommendation);
        recommendation.setDoctor(this);
    } 
	
}


