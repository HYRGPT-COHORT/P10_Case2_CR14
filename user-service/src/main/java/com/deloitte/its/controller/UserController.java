package com.deloitte.its.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.deloitte.its.dto.IssueResponseDTO;
import com.deloitte.its.dto.LoginRequestDTO;
import com.deloitte.its.dto.LoginResponseDTO;
import com.deloitte.its.dto.ProjectResponseDTO;
import com.deloitte.its.dto.SignupRequestDTO;
import com.deloitte.its.dto.SignupResponseDTO;
import com.deloitte.its.exception.UserAlreadyExistsException;
import com.deloitte.its.exception.UserNotFoundException;
import com.deloitte.its.service.UserService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService){
        this.userService = userService;
    }

    // CREATE USER
    @PostMapping
    public ResponseEntity<SignupResponseDTO> registerUser(
            @Valid @RequestBody SignupRequestDTO dto) throws UserAlreadyExistsException {

        return ResponseEntity.ok(userService.registerUser(dto));
    }

    // LOGIN
    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> login(
            @RequestBody LoginRequestDTO dto) throws UserNotFoundException {

        return ResponseEntity.ok(userService.validateUser(dto));
    }

    // GET ALL USERS
    @GetMapping
    public ResponseEntity<List<LoginResponseDTO>> getAllUsers(){

        return ResponseEntity.ok(userService.getAllUsers());
    }

    // GET USER BY ID
    @GetMapping("/{userId}")
    public ResponseEntity<LoginResponseDTO> getUserById(
            @PathVariable Integer userId) throws UserNotFoundException {

        return ResponseEntity.ok(userService.getUserById(userId));
    }

    // =========================
    // INTERSERVICE
    // =========================

    @GetMapping("/{userId}/issues")
    public ResponseEntity<List<IssueResponseDTO>> getIssuesByUserId(
            @PathVariable Integer userId) throws UserNotFoundException {

        return ResponseEntity.ok(userService.getIssuesByUserId(userId));
    }

    @GetMapping("/username/{username}/issues")
    public ResponseEntity<List<IssueResponseDTO>> getIssuesByUsername(
            @PathVariable String username) throws UserNotFoundException {

        return ResponseEntity.ok(userService.getIssuesByUsername(username));
    }
    
    @GetMapping("/{userId}/projects")
    public ResponseEntity<List<ProjectResponseDTO>> getProjectsByUser(
    		@PathVariable Integer userId) throws UserNotFoundException {
    	return ResponseEntity.ok(userService.getProjectsByUserId(userId));
    }
    
    
    
    
}