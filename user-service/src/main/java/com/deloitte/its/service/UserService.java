package com.deloitte.its.service;

import java.util.List;

import com.deloitte.its.dto.IssueResponseDTO;
import com.deloitte.its.dto.LoginRequestDTO;
import com.deloitte.its.dto.LoginResponseDTO;
import com.deloitte.its.dto.ProjectResponseDTO;
import com.deloitte.its.dto.SignupRequestDTO;
import com.deloitte.its.dto.SignupResponseDTO;
import com.deloitte.its.exception.UserAlreadyExistsException;
import com.deloitte.its.exception.UserNotFoundException;

public interface UserService {

    SignupResponseDTO registerUser(SignupRequestDTO req) throws UserAlreadyExistsException;

    List<LoginResponseDTO> getAllUsers();

    LoginResponseDTO getUserById(Integer userId) throws UserNotFoundException;

    LoginResponseDTO validateUser(LoginRequestDTO loginRequest) throws UserNotFoundException;

    List<IssueResponseDTO> getIssuesByUserId(Integer userId) throws UserNotFoundException;

    List<IssueResponseDTO> getIssuesByUsername(String username) throws UserNotFoundException;

    List<ProjectResponseDTO> getProjectsByUserId(Integer userId) throws UserNotFoundException;
}