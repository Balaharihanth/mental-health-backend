package com.project.health.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.project.health.model.Doctor;

@Repository
public interface DoctorRepository extends JpaRepository<Doctor,Long>{

	@Query("Select d from Doctor d where d.availability=TRUE ORDER BY d.availableDate ASC, d.availableTime ASC")
	Optional<Doctor> findFirstByAvailabilityTrue();
	
	List<Doctor> findByAvailabilityTrue();

}
