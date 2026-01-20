package com.project.health.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.project.health.dto.AnswerItem;
import com.project.health.dto.AttemptAnswerItem;
import com.project.health.dto.AttemptCreateRequest;
import com.project.health.dto.AttemptResponse;
import com.project.health.dto.RecommendationItem;
import com.project.health.model.Answer;
import com.project.health.model.Assessment;
import com.project.health.model.Attempt;
import com.project.health.model.Doctor;
import com.project.health.model.Question;
import com.project.health.model.Recommendation;
import com.project.health.model.User;
import com.project.health.myEnums.Option;
import com.project.health.myEnums.Risk;
import com.project.health.repository.AssessmentRepository;
import com.project.health.repository.AttemptRepository;
import com.project.health.repository.DoctorRepository;
import com.project.health.repository.QuestionRepository;
import com.project.health.repository.RecommendationRepository;
import com.project.health.repository.UserRepository;

import jakarta.persistence.EntityNotFoundException;

@Service
public class AttemptService {

    private final AttemptRepository attemptRepository;
    private final UserRepository userRepository;
    private final AssessmentRepository assessmentRepository;
    private final QuestionRepository questionRepository;
    private final DoctorRepository doctorRepository;
    private final RecommendationRepository recommendationRepository;

    public AttemptService(AttemptRepository attemptRepository,
                          UserRepository userRepository,
                          AssessmentRepository assessmentRepository,
                          QuestionRepository questionRepository,
                          DoctorRepository doctorRepository,
                          RecommendationRepository recommendationRepository) {
        this.attemptRepository = attemptRepository;
        this.userRepository = userRepository;
        this.assessmentRepository = assessmentRepository;
        this.questionRepository = questionRepository;
        this.doctorRepository = doctorRepository;
        this.recommendationRepository = recommendationRepository;
    }

    @Transactional
    public AttemptResponse createAttempt(Long userId, Long assessmentId, AttemptCreateRequest request) {
        User user = userRepository.findById(userId)
            .orElseThrow(() -> new EntityNotFoundException("User not found"));
        Assessment assessment = assessmentRepository.findById(assessmentId)
            .orElseThrow(() -> new EntityNotFoundException("Assessment not found"));

        Attempt attempt = new Attempt();
        attempt.setUser(user);
        attempt.setAssessment(assessment);
        attempt.setAnswers(new ArrayList<>());

        long total = 0L;
        for (AttemptAnswerItem item : request.answers()) {
            Question question = questionRepository.findById(item.questionId())
                .orElseThrow(() -> new EntityNotFoundException("Question not found: " + item.questionId()));

            if (!question.getAssessment().getId().equals(assessment.getId())) {
                throw new IllegalArgumentException("Question " + item.questionId() + " does not belong to assessment " + assessmentId);
            }
            
            Option selectedOption = item.selectedOption();
            if (selectedOption == null) {
                throw new IllegalArgumentException("Selected option must not be null");
            }

            Long score = (long) selectedOption.getValue();
//            if (score == null || score < 1 || score > 5) {
//                throw new IllegalArgumentException("Score must be between 1 and 5");
//            }

            Answer answer = new Answer();
            answer.setQuestion(question);
            answer.setSelectedOption(selectedOption); 
            answer.setScore(score);
            attempt.addAnswer(answer);
            
            total += score;
        }

        attempt.setTotalScore(total);
        attempt.setRiskLevel(evaluateRisk(total));

        Doctor doctor = selectDoctorForRisk(attempt.getRiskLevel());
        Recommendation rec = new Recommendation();
        rec.setAttempt(attempt);
        rec.setDoctor(doctor);
        rec.setRecommendationText(buildRecommendationText(attempt.getRiskLevel(), doctor));

        attempt.setRecommendation(rec);

        Attempt saved = attemptRepository.save(attempt);

        return toResponse(saved);
    }
    
    private Risk evaluateRisk(long totalScore) {
        if (totalScore <= 5) return Risk.LOW;
        if (totalScore <= 10) return Risk.MEDIUM;
        return Risk.HIGH;
    }

    public List<Attempt> getAttemptsByUser(Long userId) {
        return attemptRepository.findByUserId(userId);
    }

    public List<Attempt> getAttemptsByAssessment(Long assessmentId) {
        return attemptRepository.findByAssessmentId(assessmentId);
    }
    
    public Attempt getAttemptById(Long attemptId) {
    	return attemptRepository.findById(attemptId).orElseThrow(()->new RuntimeException("Attempt Not found with this id"+attemptId));
    }

    private Doctor selectDoctorForRisk(Risk risk) {
        List<Doctor> availableDoctors = doctorRepository.findByAvailabilityTrue();
        if (availableDoctors.isEmpty()) {
            throw new EntityNotFoundException("No available doctor");
        }
        return availableDoctors.get(0);
    }

    private String buildRecommendationText(Risk risk, Doctor doctor) {
        return switch (risk) {
            case LOW -> "Low risk. Monitor and follow self-care. Assigned doctor: " + doctor.getName();
            case MEDIUM -> "Moderate risk. Consider consultation. Assigned doctor: " + doctor.getName();
            case HIGH -> "High risk. Immediate consultation recommended. Assigned doctor: " + doctor.getName();
        };
    }

    private AttemptResponse toResponse(Attempt attempt) {
        List<AnswerItem> items = attempt.getAnswers().stream()
            .map(a -> new AnswerItem(a.getQuestion().getId(), a.getScore()))
            .toList();
        Recommendation rec = attempt.getRecommendation();
        RecommendationItem recItem = rec == null ? null :
            new RecommendationItem(rec.getId(), rec.getDoctor() != null ? rec.getDoctor().getId() : null, rec.getRecommendationText());
        return new AttemptResponse(
            attempt.getId(),
            attempt.getUser().getId(),
            attempt.getAssessment().getId(),
            attempt.getTotalScore(),
            attempt.getRiskLevel(),
            items,
            recItem
        );
    }
}