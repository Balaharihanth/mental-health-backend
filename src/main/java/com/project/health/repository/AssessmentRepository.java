package com.project.health.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.project.health.model.Assessment;

@Repository
public interface AssessmentRepository extends JpaRepository<Assessment,Long>{

}
