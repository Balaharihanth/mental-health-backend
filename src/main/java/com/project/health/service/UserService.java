package com.project.health.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.project.health.dto.UserDto;
import com.project.health.dto.UserResponse;
import com.project.health.exception.UserNotFoundException;
import com.project.health.model.Doctor;
import com.project.health.model.User;
import com.project.health.myEnums.Role;
import com.project.health.repository.DoctorRepository;
import com.project.health.repository.UserRepository;

@Service
public class UserService {

	private UserRepository userRepository;
	
	private DoctorRepository doctorRepository;
	

	public UserService(UserRepository userRepository, DoctorRepository doctorRepository) {
		this.userRepository = userRepository;
		this.doctorRepository = doctorRepository;
	}
	
	// create
	public User signUp(User user){
//		user.setPassword(passwordEncoder.encode(user.getPassword()));
//		user.setDoctor(null);
		User savedUser = userRepository.save(user);
        if (savedUser.getRole() == Role.DOCTOR) {
            Doctor doctor = new Doctor();
            doctor.setName(savedUser.getFirstName());
            doctor.setUser(savedUser);
            doctor.setAvailability(true);
            doctorRepository.save(doctor);
            savedUser.setDoctor(doctor);
        }

		return savedUser;
	}

	//login
	public User login(UserDto UserDto) {
		 User user = userRepository.findByUserName(UserDto.getUserName()).orElseThrow(() -> new RuntimeException("User not found"));
//	        if (!passwordEncoder.matches(password, user.getPassword())) {
//	            throw new RuntimeException("Invalid credentials");
//	        }
		 if(user.getPassword()!=null) {
			 String pass = user.getPassword();
			 if(pass.equals(UserDto.getPassword())) {
				 return user;
			 }
		 }
		 throw new RuntimeException("User not found with this name and password");
    }
	
	// readAll
	public List<User> getAllUsers() {
		return userRepository.findAll();
	}

	// readById
	public User getSpecificUser(Long id) {
		return userRepository.findById(id).orElseThrow(()->new UserNotFoundException(id));
	}

	// update
	public User updateUser(Long id, User user) {
		User u = getSpecificUser(id);
		if (user.getEmail() != null) {
			u.setEmail(user.getEmail());
		}
		if (user.getRole() != null) {
			u.setRole(user.getRole());
		}
		if (user.getFirstName() != null) {
			u.setFirstName(user.getFirstName());
		}
		if (user.getLastName() != null) {
			u.setLastName(user.getLastName());
		}
		if (user.getDateOfBirth() != null) {
			u.setDateOfBirth(user.getDateOfBirth());
		}
		if (user.getGender() != null) {
			u.setGender(user.getGender());
		}
		if (user.getPassword() != null) {
			u.setPassword(user.getPassword());
		}
		userRepository.save(u);
		return u;
	}

	// delete
	public void deleteUser(Long id, Long adminUserId) {
		User adminUser = getSpecificUser(adminUserId);
		if(adminUser!=null) {
			if (adminUser.getRole() != Role.ADMIN) {
	            throw new RuntimeException("Only admins can delete users");
	        }
			User user = userRepository.findById(id).orElseThrow(() -> new UserNotFoundException(id));
	        userRepository.delete(user);
		}
		else {
			throw new RuntimeException("No user with this id : "+adminUserId);
		}
    }

}
