package com.project.health.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.project.health.myEnums.Option;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
//@JsonIdentityInfo(generator = ObjectIdGenerators.PropertyGenerator.class, property = "id")
public class Answer {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id; 
	
	@ManyToOne
	@JoinColumn(name="question_id", nullable=false)
	@JsonBackReference("question-answer")
	private Question question;                                   // owning side                                    
	
	@ManyToOne
	@JoinColumn(name="attempt_id", nullable=false)
	@JsonBackReference("answer-attempt")
	private Attempt attempt;
	
	@Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Option selectedOption; 
	
	@Column(nullable=false)
    private Long score;
}

