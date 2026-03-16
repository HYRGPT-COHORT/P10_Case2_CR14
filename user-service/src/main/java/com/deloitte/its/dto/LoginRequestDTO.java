package com.deloitte.its.dto;

import jakarta.validation.constraints.NotBlank;

public class LoginRequestDTO {

    @NotBlank
    private String Email;

    @NotBlank
    private String password;

    public String getUsernameOrEmail() { return Email; }
    public void setUsernameOrEmail(String Email) { this.Email = Email; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
}