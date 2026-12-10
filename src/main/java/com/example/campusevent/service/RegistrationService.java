package com.example.campusevent.service;

import com.example.campusevent.dto.RegistrationDto;
import com.example.campusevent.model.Event;
import com.example.campusevent.model.Participant;
import com.example.campusevent.model.Registration;
import com.example.campusevent.model.RegistrationStatus;
import com.example.campusevent.repository.EventRepository;
import com.example.campusevent.repository.ParticipantRepository;
import com.example.campusevent.repository.RegistrationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.util.List;

@Service
public class RegistrationService {

    @Autowired
    private RegistrationRepository registrationRepository;

    @Autowired
    private EventRepository eventRepository;

    @Autowired
    private ParticipantRepository participantRepository;

    public List<RegistrationDto> getAllRegistrations() {
        return registrationRepository.findAll().stream()
                .map(this::toDto)
                .toList();
    }

    public RegistrationDto getRegistrationById(Long id) {
        Registration r = registrationRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Inscripción no encontrada"));
        return toDto(r);
    }

    public List<RegistrationDto> getRegistrationsByEventId(Long eventId) {
        if (!eventRepository.existsById(eventId)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Evento no encontrado");
        }
        return registrationRepository.findByEventId(eventId).stream()
                .map(this::toDto)
                .toList();
    }

    public List<RegistrationDto> getRegistrationsByParticipantId(Long participantId) {
        if (!participantRepository.existsById(participantId)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Participante no encontrado");
        }
        return registrationRepository.findByParticipantId(participantId).stream()
                .map(this::toDto)
                .toList();
    }

    public RegistrationDto createRegistration(RegistrationDto rDto) {
        Event event = eventRepository.findById(rDto.eventId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Evento no encontrado"));

        Participant participant = participantRepository.findById(rDto.participantId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Participante no encontrado"));

        if (registrationRepository.existsByEventIdAndParticipantId(rDto.eventId(), rDto.participantId())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "El participante ya está inscrito en este evento");
        }

        Registration registration = new Registration();
        registration.setEvent(event);
        registration.setParticipant(participant);
        registration.setRegistrationDate(rDto.registrationDate() != null ? rDto.registrationDate() : LocalDate.now());
        registration.setStatus(rDto.status() != null ? rDto.status() : RegistrationStatus.REGISTERED);

        Registration saved = registrationRepository.save(registration);
        return toDto(saved);
    }

    public RegistrationDto updateRegistration(Long id, RegistrationDto rDto) {
        Registration existing = registrationRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Inscripción no encontrada"));

        if (rDto.status() != null) {
            existing.setStatus(rDto.status());
        }
        if (rDto.registrationDate() != null) {
            existing.setRegistrationDate(rDto.registrationDate());
        }

        Registration updated = registrationRepository.save(existing);
        return toDto(updated);
    }

    public void deleteRegistration(Long id) {
        if (!registrationRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Inscripción no encontrada");
        }
        registrationRepository.deleteById(id);
    }

    private RegistrationDto toDto(Registration r) {
        return new RegistrationDto(
                r.getId(),
                r.getEvent().getId(),
                r.getParticipant().getId(),
                r.getRegistrationDate(),
                r.getStatus()
        );
    }
}