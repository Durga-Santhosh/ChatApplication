package com.service;

import java.util.List;

import com.entity.User;

public interface UserService  {
	
	User saveUeser(User user);
	
	User getUserById(Long Id);
	
	User getUserByEmail(String email);
	
	List<User> getAllUsers();

}
