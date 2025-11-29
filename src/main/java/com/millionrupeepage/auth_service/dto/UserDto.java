package com.millionrupeepage.auth_service.dto;

import java.time.LocalDateTime;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@JsonPropertyOrder({ "id", "username", "email", "password", "pixelIds", "createdOn", "updatedOn" })
public class UserDto {
	private String id;
	@NotBlank(message = "username can't be blank!")
	private String username;
	@NotBlank(message = "email is required")
	private String email;
	@NotBlank(message = "password is required")
	private String password;
	private List<String> purchasedPixelIds;
	private LocalDateTime createdOn;
	private LocalDateTime updatedOn;
}
