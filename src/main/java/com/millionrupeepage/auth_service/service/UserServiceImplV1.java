package com.millionrupeepage.auth_service.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.millionrupeepage.auth_service.dto.UserDto;
import com.millionrupeepage.auth_service.model.User;
import com.millionrupeepage.auth_service.repository.UserRepository;
import com.millionrupeepage.pixel_commons.dto.PixelEventDto;

import io.micrometer.common.util.StringUtils;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Data
@Service
@RequiredArgsConstructor
public class UserServiceImplV1 implements UserService {
	private final UserRepository userRepo;

	@Override
	public UserDto userSignUp(UserDto userdto) {
		log.info("password:{}", userdto.getPassword());
		User user = mapToEntity(userdto);
		user.setCreatedOn(LocalDateTime.now());
		User res = userRepo.save(user);
		return mapToDto(res);
	}

	@Override
	public List<UserDto> getAllUsers() {
		return userRepo.findAll().stream().map(this::mapToDto).collect(Collectors.toList());
	}

	@Override
	public boolean checkIfUserPresent(UUID userId) {
		return userRepo.existsById(userId);
	}

	@Override
	public UserDto userUpdate(UserDto dto) {
		if (dto.getId() == null) {
			throw new IllegalArgumentException("User ID is required for update");
		}
		UUID userId = UUID.fromString(dto.getId());
		User existingUser = userRepo.findById(userId).orElseThrow(() -> new RuntimeException("User not found"));
		existingUser.setUsername(dto.getUsername());
		existingUser.setEmail(dto.getEmail());
		existingUser.setPassword(dto.getPassword());
		existingUser.setPurchasedPixelIds(dto.getPurchasedPixelIds());
		existingUser.setUpdatedOn(LocalDateTime.now());
		User updatedUser = userRepo.save(existingUser);
		return mapToDto(updatedUser);
	}

	@Override
	public UserDto getUserById(String id) {

		if (!StringUtils.isNotBlank(id)) {
			throw new IllegalArgumentException("User ID is required for update");
		}
		UUID userId = UUID.fromString(id);
		User user = userRepo.findById(userId).orElseThrow(() -> new RuntimeException("User not found"));
		return mapToDto(user);

	}

	@Override
	public void deleteUserById() {
		// TODO Auto-generated method stub

	}

	@Override
	public void deleteAllUsers() {
		// TODO Auto-generated method stub

	}

	private UserDto mapToDto(User user) {
		UserDto dto = new UserDto();
		dto.setId(user.getId().toString());
		dto.setUsername(user.getUsername());
		dto.setEmail(user.getEmail());
		dto.setPassword(user.getPassword());
		dto.setPurchasedPixelIds(user.getPurchasedPixelIds());
		dto.setCreatedOn(user.getCreatedOn());
		dto.setUpdatedOn(user.getUpdatedOn());
		return dto;
	}

	private User mapToEntity(UserDto dto) {
		User user = new User();
		if (dto.getId() != null) {
			user.setId(UUID.fromString(dto.getId()));
		}
		user.setUsername(dto.getUsername());
		user.setEmail(dto.getEmail());
		user.setPassword(dto.getPassword());
		user.setPurchasedPixelIds(dto.getPurchasedPixelIds());
		return user;
	}

	public void registerPixelPurchase(PixelEventDto dto) {
		if (dto.getOwnerId() == null) {
			throw new IllegalArgumentException("User ID is required for update");
		}
		UUID userId = UUID.fromString(dto.getOwnerId());
		User existingUser = userRepo.findById(userId).orElseThrow(() -> new RuntimeException("User not found"));
		List<String> pixelIds = existingUser.getPurchasedPixelIds();
		if (pixelIds == null) {
			pixelIds = new ArrayList<>();
		}
		pixelIds.add(dto.getPixelId());
		existingUser.setPurchasedPixelIds(pixelIds);
		existingUser.setUpdatedOn(LocalDateTime.now());
		userRepo.save(existingUser);
	}

}
