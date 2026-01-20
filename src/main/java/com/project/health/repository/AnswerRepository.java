package com.project.health.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.project.health.model.Answer;

@Repository
public interface AnswerRepository extends JpaRepository<Answer,Long>{
	
	@Query("select a from Answer a where a.attempt.id=:attemptId")
	List<Answer> findByAttemptId(@Param("attemptId")Long attemptId);
	
	@Query("select a from Answer a where a.attempt.id=:attemptId and a.question.id=:questionId")
	boolean existsByAttemptIdAndQuestionId(@Param("attemptId")Long attemptId, @Param("questionId")Long questionId);
}
