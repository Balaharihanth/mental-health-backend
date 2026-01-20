package com.project.health.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.project.health.exception.QuestionNotFoundException;
import com.project.health.model.Question;
import com.project.health.repository.QuestionRepository;

@Service
public class QuestionService {

    private final QuestionRepository questionRepo;

    public QuestionService(QuestionRepository questionRepo) {
        this.questionRepo = questionRepo;
    }

    // ===================== GET ALL =====================
    public List<Question> getAllQuestions() {
        return questionRepo.findAll();
    }

    // ===================== GET BY ID =====================
    public Question getQuestionById(Long id) {
        return questionRepo.findById(id)
                .orElseThrow(() -> new QuestionNotFoundException(id));
    }

    // ===================== CREATE =====================
    public Question createQuestion(Question question) {

        // ❌ answers must NOT be sent while creating
        if (question.getAnswers() != null && !question.getAnswers().isEmpty()) {
            throw new RuntimeException("Answers should NOT be provided when creating a Question");
        }

        // ❌ options are mandatory
        if (question.getOptions() == null || question.getOptions().isEmpty()) {
            throw new RuntimeException("Options must be provided when creating a Question");
        }

        return questionRepo.save(question);
    }

    // ===================== UPDATE =====================
    public Question updateQuestion(Long id, Question question) {

        Question existing = getQuestionById(id);

        if (question.getQns() != null) {
            existing.setQns(question.getQns());
        }

        if (question.getOptions() != null && !question.getOptions().isEmpty()) {
            existing.setOptions(question.getOptions());
        }

        if (question.getAssessment() != null) {
            existing.setAssessment(question.getAssessment());
        }

        // ❌ answers must NOT be updated here
        if (question.getAnswers() != null && !question.getAnswers().isEmpty()) {
            throw new RuntimeException("Answers cannot be updated via Question update");
        }

        return questionRepo.save(existing);
    }

    // ===================== DELETE =====================
    public void deleteQuestion(Long id) {
        if (!questionRepo.existsById(id)) {
            throw new QuestionNotFoundException(id);
        }
        questionRepo.deleteById(id);
    }
}
