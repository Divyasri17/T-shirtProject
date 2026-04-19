package com.example.demo.Entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="user")
public class User {

	   @Id
	   @Column(name="user_id")
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	  private int userId;
	   
	   @Column(name="name")
	  private String name;
	   
	   @Column(name="email")
	private   String email;
	   
	   @Column(name="password")
	  private String password;
	   
	   @Column(name="phone_number")
	  private String phoneNumber;
	   
	   @Column(name="created_date")
	   private LocalDateTime createdDate = LocalDateTime.now();
	   
	   @Column(name="last_login")
	   private LocalDateTime  lastLogin;
	   
	   
	   // SETTERS AND GETTERS

	   public int getUserId() {
		   return userId;
	   }

	   public void setUserId(int userId) {
		   this.userId = userId;
	   }

	   public String getName() {
		   return name;
	   }

	   public void setName(String name) {
		   this.name = name;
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

	   public String getPhoneNumber() {
		   return phoneNumber;
	   }

	   public void setPhoneNumber(String phoneNumber) {
		   this.phoneNumber = phoneNumber;
	   }

	   public LocalDateTime getCreatedDate() {
		   return createdDate;
	   }

	   public void setCreatedDate(LocalDateTime createdDate) {
		   this.createdDate = createdDate;
	   }

	   public LocalDateTime getLastLogin() {
		   return lastLogin;
	   }

	   public void setLastLogin(LocalDateTime lastLogin) {
		   this.lastLogin = lastLogin;
	   }
	   
	   
	   
	   public User()
	   {
		
		   
	   }

	   public User(String name, String email, String password, String phoneNumber) {
		super();
		this.name = name;
		this.email = email;
		this.password = password;
		this.phoneNumber = phoneNumber;
	   }
	   
	   
	   
	   
	   
	   
	   
	   
	   
	   
	   
	   
	   
	   
	   
	   
	   
	   
	   
	   
	   
	   
	   
	   
	   
}
