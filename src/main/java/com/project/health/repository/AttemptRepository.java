package com.project.health.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.project.health.model.Attempt;

@Repository
public interface AttemptRepository extends JpaRepository<Attempt,Long>{
	
//	@Query("select a from Attempt a where a.user.id = :userId")
//    List<Attempt> findByUserId(@Param("userId") Long userId);
//
//    @Query("select a from Attempt a where a.assessment.id = :assessmentId")
//    List<Attempt> findByAssessmentId(@Param("assessmentId") Long assessmentId);
    
    List<Attempt> findByUserId(Long userId);
    
    List<Attempt> findByAssessmentId(Long assessmentId);

}
