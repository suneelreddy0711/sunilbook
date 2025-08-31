package com.sunilbook.services;

import com.sunilbook.entities.User;

public interface UserService {


	public boolean userExists(String username, String email);

	public void addUser(User user);

	public boolean validateUser(String username, String password);
	
}
