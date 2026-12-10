package com.example.campusevent.mapper;

import com.example.campusevent.dto.RegistrationDto;
import com.example.campusevent.model.Registration;

import java.util.List;

public interface RegistrationMapper {
    RegistrationDto toDTO(Registration registration);
    Registration toEntity(RegistrationDto registrationDto);

    List<RegistrationDto> toDTO (List<Registration> registrations);
}
