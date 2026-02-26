package com.example.septaop.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.septaop.entity.User;
import com.example.septaop.service.UserService;

@RestController
@RequestMapping("/api/user")
public class UserController {
	
	@Autowired
	UserService userService;

	
	@GetMapping("/getUser")
	public List<User> getAllUser(){
		return userService.getAllUser();
		
		
	}
		
	@PostMapping(value="/saveUser", consumes= {"application/json"})
	public void saveUser(@RequestBody User user) {
		 userService.saveUser(user);
		
	}
	
}
