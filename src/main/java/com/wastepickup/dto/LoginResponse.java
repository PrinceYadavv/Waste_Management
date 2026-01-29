package com.wastepickup.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

public class LoginResponse {
	private String role;

	public LoginResponse(String role) {
		this.role = role;
	}

	public String getRole() {
		return role;
	}
}