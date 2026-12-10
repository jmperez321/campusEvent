package com.example.campusevent.dto;

import com.example.campusevent.model.EventStatus;

import java.time.LocalDateTime;

public record EventDto(Long id, String title, String description, String location, LocalDateTime startDateTime, LocalDateTime endDateTime, EventStatus status) {
}
