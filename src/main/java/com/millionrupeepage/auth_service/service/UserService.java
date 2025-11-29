package com.millionrupeepage.auth_service.service;

import java.util.List;
import java.util.UUID;

import com.millionrupeepage.auth_service.dto.UserDto;

public interface UserService {

	UserDto userSignUp(UserDto user);

	List<UserDto> getAllUsers();

	UserDto getUserById(String userId);
	
	UserDto userUpdate(UserDto user);

	void deleteUserById();

	void deleteAllUsers();

	boolean checkIfUserPresent(UUID userId);
}
