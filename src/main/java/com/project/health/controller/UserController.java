package com.project.health.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.project.health.dto.UserDto;
import com.project.health.dto.UserResponse;
import com.project.health.model.User;
import com.project.health.service.UserService;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }
    
    // --- SIGN UP ---
    @PostMapping("/signup")
    public ResponseEntity<User> signUp(@RequestBody User user) {
        User createdUser = userService.signUp(user);
        return ResponseEntity.ok(createdUser);
    }

    // --- LOGIN ---
    @PostMapping("/login")
    public ResponseEntity<User> login(@RequestBody UserDto userDto) {
        User loggedInUser = userService.login(userDto);
        System.out.println("Heyy! Welcome to Health Support.....");
        return ResponseEntity.ok(loggedInUser);
    }
    
 // --- OAUTH2 LOGIN SUCCESS ---
//    @GetMapping("/oauth2/success")
//    public ResponseEntity<String> oauth2Success(@AuthenticationPrincipal OAuth2User principal) {
//        String name = principal.getAttribute("name");
//        String email = principal.getAttribute("email");
//        return ResponseEntity.ok("Welcome " + name + " (" + email + ") via Google OAuth2!");
//    }

    // --- GET ALL USERS ---
    @GetMapping
    public ResponseEntity<List<UserResponse>> getAllUsers() {
        List<User> users = userService.getAllUsers();
        List<UserResponse> responses = users.stream()
                .map(u -> new UserResponse(
                    u.getId(),
                    u.getUserName(),
                    u.getEmail(),
                    u.getRole(),
                    u.getFirstName(),
                    u.getLastName(),
                    u.getDateOfBirth(),
                    u.getGender(),
                    u.getCreatedAt(),
                    u.getUpdatedAt()
                ))
                .toList();
            return ResponseEntity.ok(responses);

    }

    // --- GET USER BY ID ---
    @GetMapping("/{id}")
    public ResponseEntity<UserResponse> getUserById(@PathVariable Long id) {
//        return ResponseEntity.ok(userService.getSpecificUser(id));
        User u = userService.getSpecificUser(id);
        UserResponse response = new UserResponse(
                    u.getId(),
                    u.getUserName(),
                    u.getEmail(),
                    u.getRole(),
                    u.getFirstName(),
                    u.getLastName(),
                    u.getDateOfBirth(),
                    u.getGender(),
                    u.getCreatedAt(),
                    u.getUpdatedAt()
                );
            return ResponseEntity.ok(response);
    }

    // --- UPDATE USER ---
    @PutMapping("/{id}")
    public ResponseEntity<User> updateUser(@PathVariable Long id,
                                           @RequestBody User user) {
        User updatedUser = userService.updateUser(id, user);
        return ResponseEntity.ok(updatedUser);
    }

    // --- DELETE USER (requires adminUserId) ---
    @DeleteMapping("/{id}/admin/{adminId}")
    public ResponseEntity<String> deleteUser(@PathVariable Long id,
                                             @PathVariable("adminId") Long adminUserId) {
        userService.deleteUser(id, adminUserId);
        return ResponseEntity.ok("User deleted successfully");
    }

}