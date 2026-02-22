package com.krishna9787.todo_app_spring_backend.todo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.krishna9787.todo_app_spring_backend.users.User;

public interface TodoRepository extends JpaRepository<Todo, Integer>{
	
	public List<Todo> findByUser(User user);

}
