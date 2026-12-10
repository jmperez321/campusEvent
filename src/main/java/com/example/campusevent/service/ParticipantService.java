package com.example.campusevent.service;


import com.example.campusevent.dto.ParticipantDto;
import com.example.campusevent.model.Participant;
import com.example.campusevent.repository.ParticipantRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class ParticipantService {
    @Autowired
    private ParticipantRepository participantRepository;

    public List<ParticipantDto> getAllParticipants() {
        /*List<Participant> lc = participantRepository.findAll();
        List<ParticipantDto> lcdto = lc.stream()
                .map(e -> new ParticipantDto(
                        e.getId(),
                        e.getName(),
                        e.getEmail(),
                        e.getRegistrations(),
                        e.getStartDateTime(),
                        e.getEndDateTime(),
                        e.getParticipantStatus()))
                .toList();
        return lcdto;*/
        return participantRepository.findAll().stream()
                .map(this::toDto)
                .toList();
    }

    public ParticipantDto getParticipantById(Long id) {
       /* Participant e = participantRepository.findById(id);
        ParticipantDto eDto = new ParticipantDto(
                e.getId(),
                e.getName(),
                e.getEmail(),
                e.getRegistrations(),
                e.getStartDateTime(),
                e.getEndDateTime(),
                e.getParticipantStatus());
        return eDto;*/
        Participant e = participantRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Participante no encontrado"));
        return toDto(e);
    }

    public List<ParticipantDto> getParticipantsByName(String name) {
        List<Participant> lc = participantRepository.findByName(name);
        List<ParticipantDto> lcdto = lc.stream()
                .map(this::toDto)
                .toList();
        return lcdto;
    }

    public ParticipantDto createParticipant(ParticipantDto participantDto) {

        Participant participant = new Participant();
        participant.setName(participantDto.name());
        participant.setEmail(participantDto.email());


        Participant saved = participantRepository.save(participant);
        return toDto(saved);
    }

    public ParticipantDto updateParticipant(Long id, ParticipantDto participantDto) {
        Participant existing = participantRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Participanto no encontrado"));

        existing.setName(participantDto.name());
        existing.setEmail(participantDto.email());



        Participant updated = participantRepository.save(existing);
        return toDto(updated);
    }

    public void deleteParticipant(Long id) {
        if (!participantRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Participanto no encontrado");
        }
        participantRepository.deleteById(id);
    }

    private ParticipantDto toDto(Participant p) {
        return new ParticipantDto(
                p.getId(),
                p.getName(),
                p.getEmail()
        );
    }


}
