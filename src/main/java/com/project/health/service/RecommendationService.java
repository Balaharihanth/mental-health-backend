package com.project.health.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.project.health.model.Attempt;
import com.project.health.model.Doctor;
import com.project.health.model.Recommendation;
import com.project.health.myEnums.Risk;
import com.project.health.repository.DoctorRepository;
import com.project.health.repository.RecommendationRepository;

@Service
public class RecommendationService {

    @Autowired
    private RecommendationRepository recommendationRepository;

    @Autowired
    private DoctorRepository doctorRepository;
    

    public Recommendation generateRecommendation(Attempt attempt) {
        Recommendation recommendation = new Recommendation();
        recommendation.setAttempt(attempt);

        Risk riskLevel = attempt.getRiskLevel();
        if (riskLevel == Risk.LOW) {
            recommendation.setRecommendationText("Stay positive! You're doing great.");
        } 
        else if (riskLevel == Risk.MEDIUM) {
            recommendation.setRecommendationText("Consider consulting a doctor.");
            Doctor doctor = doctorRepository.findFirstByAvailabilityTrue().orElseThrow(()->new RuntimeException("Doctor not available"));
            if(doctor==null) {
            	throw new RuntimeException("No available doctor");
            }
            recommendation.setDoctor(doctor);
        } 
        else if(riskLevel == Risk.HIGH){
            recommendation.setRecommendationText("High risk detected. Consult a doctor immediately.");
            Doctor doctor = doctorRepository.findFirstByAvailabilityTrue().orElseThrow(()->new RuntimeException("Doctor not available"));
            if(doctor==null) {
            	throw new RuntimeException("No available doctor");
            }
            recommendation.setDoctor(doctor);
        }
        return recommendationRepository.save(recommendation);
    }
    
    
    public List<Recommendation> getAllRecommendations() {
        return recommendationRepository.findAll();
    }

    
    public Recommendation getRecommendationById(Long id) {
        return recommendationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Recommendation not found"));
    }

    
    public Boolean deleteRecommendation(Long id) {
    	if(recommendationRepository.existsById(id)) {
    		recommendationRepository.deleteById(id);
    		return true;
    	}
        return false;
    }

}



