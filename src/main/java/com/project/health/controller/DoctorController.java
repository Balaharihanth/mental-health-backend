package com.project.health.controller;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.project.health.dto.AvailabilityUpdateRequest;
import com.project.health.model.Doctor;
import com.project.health.service.DoctorService;

@RestController
@RequestMapping("/doctors")
public class DoctorController {

    private final DoctorService doctorService;

    public DoctorController(DoctorService doctorService) {
        this.doctorService = doctorService;
    }

    // --- CREATE DOCTOR ---
    @PostMapping
    public ResponseEntity<Doctor> createDoctor(@RequestBody Doctor doctor) {
        Doctor createdDoctor = doctorService.saveDoctor(doctor);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdDoctor);
    }

    // --- GET ALL DOCTORS ---
    @GetMapping
    public ResponseEntity<List<Doctor>> getAllDoctors() {
        return ResponseEntity.ok(doctorService.getAllDoctors());
    }
    
//    @GetMapping
//    public ResponseEntity<List<Doctor>> list(@RequestParam(required = false) Boolean available){
//        return ResponseEntity.ok(Boolean.TRUE.equals(available) ? doctorService.listAvailable() : doctorService.getAllDoctors());
//    }


    // --- GET DOCTOR BY ID ---
    @GetMapping("/{id}")
    public ResponseEntity<Doctor> getDoctorById(@PathVariable Long id) {
        return ResponseEntity.ok(doctorService.getDoctorById(id));
    }

    // --- UPDATE DOCTOR ---
    @PutMapping("/{id}")
    public ResponseEntity<Doctor> updateDoctor(@PathVariable Long id,
                                               @RequestBody Doctor doctor) {
        // Better: delegate to a dedicated update method in service
        Doctor updatedDoctor = doctorService.updateDoctor(id, doctor);
        return ResponseEntity.ok(updatedDoctor);
    }

    // --- DELETE DOCTOR ---
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDoctor(@PathVariable Long id) {
        doctorService.deleteDoctor(id);
        return ResponseEntity.noContent().build();
    }


    // --- CHANGE AVAILABILITY ---
    @PatchMapping("/{doctorId}/updateAvailability")
    public ResponseEntity<Doctor> updateAvailability(@PathVariable Long doctorId,
        @RequestBody AvailabilityUpdateRequest request) {
        Doctor doctor = doctorService.updateAvailability(doctorId, request.availability(), request.date(), request.time());
        return ResponseEntity.ok(doctor);
    }
    
}