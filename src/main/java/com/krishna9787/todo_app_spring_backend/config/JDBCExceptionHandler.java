package com.krishna9787.todo_app_spring_backend.config;

import org.hibernate.exception.JDBCConnectionException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class JDBCExceptionHandler {
	
	@ExceptionHandler(JDBCConnectionException.class) 
	public ResponseEntity<String> handleJDBCError(JDBCConnectionException ex) {
		System.out.println("Inside JBCD error method");
		return new ResponseEntity<>(ex.getErrorMessage(), HttpStatus.BAD_REQUEST);
	}

}
