package com.millionrupeepage.auth_service.service;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import com.millionrupeepage.pixel_commons.dto.PixelEventDto;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
@Slf4j
@Service
@AllArgsConstructor
public class PixelEventListener {
	
	private final UserServiceImplV1 userService;
	
	@KafkaListener(topics = "pixel-events", groupId = "user-service-group", containerFactory = "kafkaListenerContainerFactory")
	public void handlePixelEvents(PixelEventDto event) {
		log.info("Kafka message:{}", event);
		userService.registerPixelPurchase(event);
	}

}
