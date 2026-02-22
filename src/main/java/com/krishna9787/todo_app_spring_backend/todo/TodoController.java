package com.krishna9787.todo_app_spring_backend.todo;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.krishna9787.todo_app_spring_backend.users.User;
import com.krishna9787.todo_app_spring_backend.users.UserRepository;

@RestController
@CrossOrigin(value = "http://localhost:3000", allowCredentials = "true")
public class TodoController {
	
	private TodoRepository todoRepository;
	private UserRepository userRepository;
	
	public TodoController(TodoRepository todoRepository, UserRepository userRepository) {
		super();
		this.todoRepository = todoRepository;
		this.userRepository = userRepository;
	}


	@GetMapping("/user/{username}/todos")
	public ResponseEntity<List<Todo>> getTodosByUsername(@PathVariable String username) {
		User user;
		try {
			user = userRepository.findByUsername(username).get();
		} catch (Exception e) {
			return new ResponseEntity<List<Todo>>(HttpStatus.BAD_REQUEST);
		}
		List<Todo> todos;
		try {
		todos = todoRepository.findByUser(user);
		} catch (Exception e) {
			return new ResponseEntity<List<Todo>>(HttpStatus.BAD_REQUEST);
		}
		
		return ResponseEntity.ok(todos);
	}
	
	@PostMapping("/user/{username}/todo")
	public ResponseEntity<Todo> saveTodoByUsername(@PathVariable String username, @RequestBody Todo todo) {
		System.out.println(todo);
		User user;
		try {
			user = userRepository.findByUsername(username).get();
		} catch (Exception e) {
			return new ResponseEntity(HttpStatus.BAD_REQUEST);
		}
		Todo savedTodo;
		System.out.println("Inside post method"+todo);
		try {
			todo.setUser(user);
			savedTodo = todoRepository.save(todo);
		} catch (Exception e) {
			return new ResponseEntity<Todo>(HttpStatus.INTERNAL_SERVER_ERROR);
		}
		
		return ResponseEntity.ok(savedTodo);
	}
	
	@DeleteMapping("/user/{username}/todo/{todoId}")
	public ResponseEntity<List<Todo>>deleteTodoByUsername(@PathVariable String username, @PathVariable int todoId) {
		System.out.println(todoId);
		
		try {
			todoRepository.deleteById(todoId);
		} catch (Exception e) {
			return new ResponseEntity<List<Todo>>(HttpStatus.BAD_REQUEST);
		}
		User user;
		try {
			user = userRepository.findByUsername(username).get();
		} catch (Exception e) {
			return new ResponseEntity<List<Todo>>(HttpStatus.BAD_REQUEST);
		}
		List<Todo> todos;
		try {
		todos = todoRepository.findByUser(user);
		} catch (Exception e) {
			return new ResponseEntity<List<Todo>>(HttpStatus.BAD_REQUEST);
		}
		return ResponseEntity.ok(todos);
	}
	
	@PutMapping("/user/{username}/todo/{todoId}")
	public ResponseEntity<Todo> updateTodoByUsername(@PathVariable String username, @PathVariable int todoId, @RequestBody Todo todo) {
		System.out.println("Inside put method:"+todo);
		User user;
		try {
			user = userRepository.findByUsername(username).get();
		} catch (Exception e) {
			return new ResponseEntity(HttpStatus.BAD_REQUEST);
		}
		Todo updatedTodo;
		try {
			todo.setUser(user);
			updatedTodo = todoRepository.save(todo);
			
		} catch (Exception e) {
			return new ResponseEntity(HttpStatus.BAD_REQUEST);
		}
		return ResponseEntity.ok(updatedTodo);
	}
	
	@GetMapping("/user/{username}/todo/{todoId}")
	public ResponseEntity<Todo> getTodoByUsernameAndTodoID(@PathVariable String username, @PathVariable int todoId) {
		Todo requiredTodo;
		try {
		requiredTodo = todoRepository.findById(todoId).get();
		} catch (Exception e) {
			return new ResponseEntity<Todo>(HttpStatus.BAD_REQUEST);
		}
		System.out.println("Inside update todo"+requiredTodo);
		return ResponseEntity.ok(requiredTodo);
	}

}
