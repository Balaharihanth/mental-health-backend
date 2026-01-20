package com.project.health.service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.project.health.model.Doctor;
import com.project.health.model.User;
import com.project.health.repository.DoctorRepository;
import com.project.health.repository.UserRepository;

import jakarta.persistence.EntityNotFoundException;

@Service
public class DoctorService {

    private final DoctorRepository doctorRepository;
    private final UserRepository userRepository;

    public DoctorService(DoctorRepository doctorRepository, UserRepository userRepository) {
        this.doctorRepository = doctorRepository;
        this.userRepository = userRepository;
    }

    // Create or update doctor
    public Doctor saveDoctor(Doctor doctor) {
        if (!doctor.getRecommendations().isEmpty()) {
            throw new IllegalArgumentException("Recommendations cannot be set directly when creating a doctor");
        }
        return doctorRepository.save(doctor);
    }

    // Get all doctors
    public List<Doctor> getAllDoctors() {
        return doctorRepository.findAll();
    }

    // Get doctor by ID
    public Doctor getDoctorById(Long id) {
        return doctorRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Doctor not found"));
    }

    //update
    public Doctor updateDoctor(Long id, Doctor doctorDetails) {
        Doctor existingDoctor = getDoctorById(id);
        // Update only the fields you want to allow changes for
        existingDoctor.setName(doctorDetails.getName());
        existingDoctor.setAvailability(doctorDetails.getAvailability());
        existingDoctor.setAvailableDate(doctorDetails.getAvailableDate());
        existingDoctor.setAvailableTime(doctorDetails.getAvailableTime());
        return doctorRepository.save(existingDoctor);
    }
    
    // Delete doctor
    public void deleteDoctor(Long id) {
        if (!doctorRepository.existsById(id)) {
            throw new EntityNotFoundException("Doctor not found");
        }
        doctorRepository.deleteById(id);
    }

    // update availability
    public Doctor updateAvailability(Long doctorId, boolean availability, LocalDate date, LocalDateTime time) {
        Doctor doctor = getDoctorById(doctorId);
        doctor.setAvailability(availability);
        doctor.setAvailableDate(date);
        doctor.setAvailableTime(time);
        return doctorRepository.save(doctor);
    }
    
    public List<Doctor> listAvailable(){ 
    	return doctorRepository.findByAvailabilityTrue(); 
    }


}