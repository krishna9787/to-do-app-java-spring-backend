package com.krishna9787.todo_app_spring_backend.users;

import java.net.URI;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;

import com.krishna9787.todo_app_spring_backend.auth.UserAuthentication;

@RestController()
@CrossOrigin(value = "http://localhost:3000", allowCredentials = "true")
public class UserController {

	private UserRepository userRepo;
	
	@Autowired
	private PasswordEncoder passwordEncoder;
	

	public UserController(UserRepository userRepo) {
		super();
		this.userRepo = userRepo;
	}
	

	@GetMapping(value ="/basicAuth")
	public String basicAuthCheck() {
		System.out.println("Inside basic auth check");
		return "Success";
	}
	
	@GetMapping(value = "/users")
	public List<User> getAllUsers() {
		return userRepo.findAll();
	}
	
	@PostMapping("/users/signup")
	public ResponseEntity<String> signUp(@RequestBody User user) {
		String encodedPassword = passwordEncoder.encode(user.getPassword());
		user.setPassword(encodedPassword);
		System.out.println(user);
		try {
			userRepo.save(user);
		} catch (Exception e) {
			if (e.getMessage().contains("Unique index or primary key violation")) {
				System.out.println("inside unique one");
				return new ResponseEntity<>("Username already exists", HttpStatus.ACCEPTED);
			}
			return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
		}

		return new ResponseEntity<>("Created successfully", HttpStatus.OK);
		
	}
}
