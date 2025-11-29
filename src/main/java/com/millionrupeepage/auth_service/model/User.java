package com.millionrupeepage.auth_service.model;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "users_table")
public class User {
	    @Id
	    @GeneratedValue(strategy = GenerationType.AUTO)
	    private UUID id;
	    @Column(name = "user_name")
	    private String username;
	    private String email;
	    private String password;
	    @Column(name = "purchased_pixels")
	    private List<String> purchasedPixelIds; 
	    @Column(name = "created_on")
	    private LocalDateTime createdOn;
	    @Column(name = "updated_on")
	    private LocalDateTime updatedOn;
}
