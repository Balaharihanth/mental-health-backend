package com.project.health.model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.project.health.myEnums.Risk;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.PrePersist;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
//@JsonIdentityInfo(generator = ObjectIdGenerators.PropertyGenerator.class, property = "id")
public class Attempt {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	
	@ManyToOne
	@JoinColumn(name="user_id")
	@JsonBackReference("user-attempt")
	private User user;
	
	@ManyToOne
	@JoinColumn(name="assessment_id")
	@JsonBackReference("attempt-assessment")
	private Assessment assessment;
	
	@OneToMany(mappedBy="attempt",cascade=CascadeType.ALL,orphanRemoval=true)
	@JsonManagedReference("answer-attempt")
	private List<Answer> answers = new ArrayList<>();
	
	private Long totalScore;
	
	@Enumerated(EnumType.STRING)
	private Risk riskLevel;
	
	@OneToOne(mappedBy="attempt", cascade=CascadeType.ALL, orphanRemoval = true)
	private Recommendation recommendation;
	
    private LocalDateTime submittedAt;

    @PrePersist 
    protected void onCreate() {
        if (totalScore == null) totalScore = 0L;
        submittedAt = LocalDateTime.now();
    }

    public void addAnswer(Answer answer) {
        answers.add(answer);
        answer.setAttempt(this);
    }
	
}

