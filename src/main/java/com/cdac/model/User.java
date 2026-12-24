package com.cdac.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;

@Entity
public class User {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	@Column(name = "username" ,unique = true)
	private String username;
	private String name;
	private String role;
	@Column(nullable = false)
	private String password;
	
	@OneToOne
    @JoinColumn(name = "student_id", unique = true)
    private Student student;
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getRole() {
		return role;
	}
	public void setRole(String role) {
		this.role = role;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	
public Student getStudent() {
		return student;
	}
	public void setStudent(Student student) {
		this.student = student;
	}
public User(int id, String username, String name, String role, String password, Student student) {
		super();
		this.id = id;
		this.username = username;
		this.name = name;
		this.role = role;
		this.password = password;
		this.student = student;
	}
public User() {
	// TODO Auto-generated constructor stub
}
}
