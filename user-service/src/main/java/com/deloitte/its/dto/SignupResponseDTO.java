package com.deloitte.its.dto;

import com.deloitte.its.entity.Role;

import lombok.Data;

@Data
public class SignupResponseDTO {

    private String name;
    private Role role;
    private String email;
    private String profile;
}