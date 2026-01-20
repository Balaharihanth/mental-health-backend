package com.project.health.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.project.health.model.Recommendation;

@Repository
public interface RecommendationRepository extends JpaRepository<Recommendation,Long>{
	
    List<Recommendation> findByDoctorId(Long doctorId);

}
