package com.example.septaop.entity;

public class User {
	
	private long Id;
	private String firstName;
	private String lastName;
	private String email;
	private String password;
	
	
	public User() {
		super();
	}
	public User(long Id, String firstName, String lastName, String email, String password) {
		super();
		this.Id = Id;
		this.firstName = firstName;
		this.lastName = lastName;
		this.email = email;
		this.password = password;
	}
	public long getId() {
		return Id;
	}
	public void setId(long id) {
		this.Id = Id;
	}
	public String getFirstName() {
		return firstName;
	}
	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}
	public String getLastName() {
		return lastName;
	}
	public void setLastName(String lastName) {
		this.lastName = lastName;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}

}
