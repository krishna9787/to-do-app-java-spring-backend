package com.krishna9787.todo_app_spring_backend.todo;




import java.time.LocalDate;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import com.krishna9787.todo_app_spring_backend.users.User;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "todo")
public class Todo {
	
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private int id;
	@Column(unique = true, nullable = false)
	private String description;
	
	private LocalDate date;
	private boolean isDone;
	@CreationTimestamp
	@Column(updatable = false, name="created_at")
	private LocalDate createdAt;
	
	@UpdateTimestamp
	@Column(updatable = false, name="updated_at")
	private LocalDate updatedAt;
	
	@ManyToOne(fetch = FetchType.LAZY)
	private User user;

	public Todo() {}

	public Todo(String description, LocalDate date, boolean isDone) {
		super();
		this.description = description;
		this.date = date;
		this.isDone = isDone;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public LocalDate getDate() {
		return date;
	}

	public void setDate(LocalDate date) {
		this.date = date;
	}

	public boolean isDone() {
		return isDone;
	}

	public void setDone(boolean isDone) {
		this.isDone = isDone;
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}

	@Override
	public String toString() {
		return "Todo [id=" + id + ", description=" + description + ", date=" + date + ", isDone=" + isDone + "]";
	}
	
	
	
}
