package com.millionrupeepage.auth_service.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.millionrupeepage.auth_service.model.User;

public interface UserRepository extends JpaRepository<User, UUID> {

}
