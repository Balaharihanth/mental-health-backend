package com.project.health.service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.project.health.dto.AssessmentResponse;
import com.project.health.dto.QuestionResponse;
import com.project.health.model.Assessment;
import com.project.health.model.Attempt;
import com.project.health.model.Question;
import com.project.health.repository.AssessmentRepository;
import com.project.health.repository.QuestionRepository;

import jakarta.persistence.EntityNotFoundException;

@Service
public class AssessmentService {

    @Autowired
    private AssessmentRepository assessmentRepository;

    @Autowired
    private QuestionRepository questionRepository;

    // --- CREATE ASSESSMENT ---
    public Assessment saveAssessment(Assessment assessment) {
        // Prevent invalid associations at creation
        if (assessment.getAttempts() != null && !assessment.getAttempts().isEmpty()) {
            throw new RuntimeException("Attempts cannot be provided when creating an assessment");
        }
        // Handle questions: check if new or existing
        if (assessment.getQuestions() != null) {
            List<Question> mappedQuestions = new ArrayList<>();
            for (Question q : assessment.getQuestions()) {
            	Question managed;
                if (q.getId() != null) {
                    // existing question → fetch managed entity
                    Question existing = questionRepository.findById(q.getId())
                            .orElseThrow(() -> new EntityNotFoundException("Question not found"));
                    managed = existing;
                } else {
                    // new question
                	managed = q;
                }
                managed.setAssessment(assessment);
                mappedQuestions.add(managed);
            }
            assessment.setQuestions(mappedQuestions);
        }

        return assessmentRepository.save(assessment);
    }

    // --- GET ALL ---
    public List<Assessment> getAllAssessments() {
        return assessmentRepository.findAll();
    }

    // --- GET BY ID ---
    public Assessment getAssessmentById(Long id) {
        return assessmentRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Assessment not found"));
    }

    // --- UPDATE ---
    public Assessment updateAssessment(Long id, Assessment assessment) {
        Assessment found = getAssessmentById(id);
        if (assessment.getQuestions() != null) {
            List<Question> mappedQuestions = new ArrayList<>();
            for (Question q : assessment.getQuestions()) {
                Question managed;
                if (q.getId() != null) {
                    managed = questionRepository.findById(q.getId())
                            .orElseThrow(() -> new EntityNotFoundException("Question not found"));
                } 
                else {
                    managed = q;
                }
                // set both sides
                managed.setAssessment(found);
                mappedQuestions.add(managed);
            }
            found.setQuestions(mappedQuestions);
        }
        if (assessment.getAttempts() != null) {
            for (Attempt at : assessment.getAttempts()) {
                found.addAttempt(at);
            }
        }
        return assessmentRepository.save(found);
    }

    // --- DELETE ---
    public void deleteAssessment(Long id) {
        if (!assessmentRepository.existsById(id)) {
            throw new EntityNotFoundException("Assessment not found");
        }
        assessmentRepository.deleteById(id);
    }

    // --- ADD QUESTION ---
    public Assessment addQuestion(Long assessmentId, Question question) {
        Assessment assessment = getAssessmentById(assessmentId);

        if (question.getId() != null) {
            Question existing = questionRepository.findById(question.getId())
                    .orElseThrow(() -> new EntityNotFoundException("Question not found"));
            existing.setAssessment(assessment);
            assessment.addQuestion(existing);
        } 
        else {
        	question.setAssessment(assessment);
            assessment.addQuestion(question);
        }
        return assessmentRepository.save(assessment);
    }

    // --- ADD ATTEMPT ---
    public Assessment addAttempt(Long assessmentId, Attempt attempt) {
        Assessment assessment = getAssessmentById(assessmentId);
        assessment.addAttempt(attempt);
        return assessmentRepository.save(assessment);
    }

}