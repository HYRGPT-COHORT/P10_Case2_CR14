package com.deloitte.its.dto;


public class LoginResponseDTO {

    private Integer userId;
    private String username;
    private String email;
    private String fullName;
    private String message;

    public LoginResponseDTO() {}

    public LoginResponseDTO(Integer userId, String username, String email, String fullName, String message) {
        this.userId = userId;
        this.username = username;
        this.email = email;
        this.fullName = fullName;
        this.message = message;
    }

	public Integer getUserId() {
		return userId;
	}

	public void setUserId(Integer userId) {
		this.userId = userId;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getFullName() {
		return fullName;
	}

	public void setFullName(String fullName) {
		this.fullName = fullName;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

    
}