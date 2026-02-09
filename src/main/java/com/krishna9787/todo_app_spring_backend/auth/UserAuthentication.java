package com.krishna9787.todo_app_spring_backend.auth;

import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

//@Configuration
public class UserAuthentication {
	
	private PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}
	
	public boolean didPasswordMatch(String password, String confirmPassword) {
		return password.equals(confirmPassword);
	}
	
	public String encodePassword(String password) {
		return passwordEncoder().encode(password);
	}

}
