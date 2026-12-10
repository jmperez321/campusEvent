package com.example.campusevent.mapper;

import com.example.campusevent.dto.ParticipantDto;
import com.example.campusevent.model.Participant;

import java.util.List;

public interface ParticipantMapper {
    ParticipantDto toDTO(Participant participant);
    Participant toEntity(ParticipantDto participantDto);

    List<ParticipantDto> toDTO (List<Participant> participants);
}
