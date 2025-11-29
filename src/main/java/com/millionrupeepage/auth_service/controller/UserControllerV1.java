package com.millionrupeepage.auth_service.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.millionrupeepage.auth_service.dto.UserDto;
import com.millionrupeepage.auth_service.service.UserService;

import lombok.AllArgsConstructor;

@RestController
@RequestMapping("/api/v1/users")
@Validated
@AllArgsConstructor
public class UserControllerV1 {
	private final UserService userService;

	@PostMapping("/sign-up")
	public ResponseEntity<UserDto> userSignUp(@RequestBody UserDto userDto) {
		return ResponseEntity.ok(userService.userSignUp(userDto));
	}

	@GetMapping("/check/{userId}")
	public ResponseEntity<Boolean> checkIfUserPresent(@PathVariable String userId) {
		try {
			boolean isPresent = userService.checkIfUserPresent(UUID.fromString(userId));
			return ResponseEntity.ok(isPresent);
		} catch (IllegalArgumentException ex) {
			return ResponseEntity.badRequest().body(false);
		}
	}
	
	@GetMapping("/{userId}")
	public ResponseEntity<UserDto> getUserById(@PathVariable String userId) {
		UserDto res = userService.getUserById(userId);
		return ResponseEntity.ok(res);
	}

	@GetMapping("/Users")
	public ResponseEntity<List<UserDto>> getAllUsers() {
		List<UserDto> res = userService.getAllUsers();
		return ResponseEntity.ok(res);
	}
}
