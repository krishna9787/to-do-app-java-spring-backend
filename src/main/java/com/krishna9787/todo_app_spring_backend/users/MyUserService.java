package com.krishna9787.todo_app_spring_backend.users;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class MyUserService implements UserDetailsService{
	
	private UserRepository userRepo; 
	
	public MyUserService(UserRepository userRepo) {
		this.userRepo = userRepo;
	}

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
//		 TODO Auto-generated method stub
		System.out.println("Finding user: "+userRepo.findByUsername(username));
		return userRepo.findByUsername(username).orElseThrow(() -> new UsernameNotFoundException("User not found"));

	}
	
}
