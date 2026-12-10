package com.example.campusevent.dto;

import com.example.campusevent.model.RegistrationStatus;

import java.time.LocalDate;

public record RegistrationDto(
        Long id,
        Long eventId,
        Long participantId,
        LocalDate registrationDate,
        RegistrationStatus status
) {}
