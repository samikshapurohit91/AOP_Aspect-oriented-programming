package com.example.septaop.servicee.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.septaop.entity.User;
import com.example.septaop.service.UserService;

import jakarta.annotation.PostConstruct;

@Service
public class UserServiceImpl implements UserService {
	
	private List<User> userList;         //define
	
	@PostConstruct
	public void init() {
		userList= new ArrayList<>();           //declare
	}
	
	
	@Override
	public List<User> getAllUser() {
		// TODO Auto-generated method stub
		//System.out.println("In getAllUser()");
		System.out.println(userList.size());
		
		return userList;
	}

	@Override
	public void saveUser(User user) {
		// TODO Auto-generated method stub
		userList.add(user);
		
	}
	
	

}
