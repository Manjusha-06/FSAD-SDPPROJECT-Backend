package com.klu.dto;

import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LoginRequest {
	@NotEmpty(message = "Username must be not Empty")
	private String username;
	@NotEmpty(message = "Password must be not Empty")
	private String password;
}
