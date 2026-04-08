package com.klu.dto;

import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RegisterRequest {
	@NotEmpty(message = "Username is required")
	private String username;
	@NotEmpty(message = "Password is required")
	private String password;
	@NotEmpty(message = "Role is required")
	private String role;
}
