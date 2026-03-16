package com.deloitte.its.service.impl;

import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestTemplate;

import com.deloitte.its.client.IssueServiceClient;
import com.deloitte.its.dto.IssueResponseDTO;
import com.deloitte.its.dto.LoginRequestDTO;
import com.deloitte.its.dto.LoginResponseDTO;
import com.deloitte.its.dto.ProjectResponseDTO;
import com.deloitte.its.dto.SignupRequestDTO;
import com.deloitte.its.dto.SignupResponseDTO;
import com.deloitte.its.entity.User;
import com.deloitte.its.exception.UserAlreadyExistsException;
import com.deloitte.its.exception.UserNotFoundException;
import com.deloitte.its.repository.UserRepo;
import com.deloitte.its.service.UserService;

@Service
@Transactional
public class UserServiceImpl implements UserService {

    private final UserRepo userRepo;
    private final IssueServiceClient issueClient;

    @Autowired
    private RestTemplate restTemplate;

    private final PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public UserServiceImpl(UserRepo userRepo, IssueServiceClient issueClient) {
        this.userRepo = userRepo;
        this.issueClient = issueClient;
    }

    // =========================
    // REGISTER USER
    // =========================

    @Override
    public SignupResponseDTO registerUser(SignupRequestDTO req)
            throws UserAlreadyExistsException {

        if (userRepo.existsBynameIgnoreCase(req.getName())) {
            throw new UserAlreadyExistsException(
                    "Username already exists: " + req.getName());
        }

        if (userRepo.existsByEmailIgnoreCase(req.getEmail())) {
            throw new UserAlreadyExistsException(
                    "Email already exists: " + req.getEmail());
        }

        User user = new User();

        user.setName(req.getName());
        user.setRole(req.getRole());
        user.setEmail(req.getEmail());
        user.setPassword(passwordEncoder.encode(req.getPassword()));
        user.setProfile(req.getProfile());

        User saved = userRepo.save(user);

        SignupResponseDTO res = new SignupResponseDTO();
        res.setName(saved.getName());
        res.setRole(saved.getRole());
        res.setEmail(saved.getEmail());
        res.setProfile(saved.getProfile());

        return res;
    }

    // =========================
    // GET ALL USERS
    // =========================

    @Override
    @Transactional(readOnly = true)
    public List<LoginResponseDTO> getAllUsers() {

        return userRepo.findAll()
                .stream()
                .map(u -> toLoginResponse(u, null))
                .toList();
    }

    // =========================
    // GET USER BY ID
    // =========================

    @Override
    @Transactional(readOnly = true)
    public LoginResponseDTO getUserById(Integer userId)
            throws UserNotFoundException {

        User user = userRepo.findById(userId)
                .orElseThrow(() ->
                        new UserNotFoundException("User not found: " + userId));

        return toLoginResponse(user, null);
    }

    // =========================
    // LOGIN USER
    // =========================

    @Override
    @Transactional(readOnly = true)
    public LoginResponseDTO validateUser(LoginRequestDTO loginRequest)
            throws UserNotFoundException {

        String key = loginRequest.getUsernameOrEmail();

        User user = userRepo.findBynameIgnoreCase(key)
                .or(() -> userRepo.findByEmailIgnoreCase(key))
                .orElseThrow(() ->
                        new UserNotFoundException(
                                "Invalid username/email or password"));

        if (!passwordEncoder.matches(
                loginRequest.getPassword(),
                user.getPassword())) {

            throw new UserNotFoundException(
                    "Invalid username/email or password");
        }

        return toLoginResponse(user, "Login successful");
    }

    // =========================
    // INTERSERVICE (Feign)
    // USER → ISSUE SERVICE
    // =========================

    @Override
    @Transactional(readOnly = true)
    public List<IssueResponseDTO> getIssuesByUserId(Integer userId)
            throws UserNotFoundException {

        if (!userRepo.existsById(userId)) {
            throw new UserNotFoundException("User not found: " + userId);
        }

        return issueClient.getIssuesByUserId(userId);
    }

    @Override
    @Transactional(readOnly = true)
    public List<IssueResponseDTO> getIssuesByUsername(String username)
            throws UserNotFoundException {

        User user = userRepo.findBynameIgnoreCase(username)
                .orElseThrow(() ->
                        new UserNotFoundException(
                                "User not found: " + username));

        return issueClient.getIssuesByOwner(user.getUserId());
    }

    // =========================
    // INTERSERVICE (RestTemplate)
    // USER → PROJECT SERVICE
    // =========================

    @Override
    @Transactional(readOnly = true)
    public List<ProjectResponseDTO> getProjectsByUserId(Integer userId)
            throws UserNotFoundException {

        if (!userRepo.existsById(userId)) {
            throw new UserNotFoundException("User not found: " + userId);
        }

        String url = "http://localhost:8092/api/projects/owner/" + userId;

        ProjectResponseDTO[] projects =
                restTemplate.getForObject(url, ProjectResponseDTO[].class);

        if (projects == null) {
            return List.of();
        }

        return Arrays.asList(projects);
    }

    // =========================
    // DTO CONVERTER
    // =========================

    private LoginResponseDTO toLoginResponse(User user, String message) {

        return new LoginResponseDTO(
                user.getUserId(),
                user.getName(),
                user.getEmail(),
                user.getName(),
                message
        );
    }
}