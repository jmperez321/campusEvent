package com.example.campusevent.service;

import com.example.campusevent.dto.EventDto;
import com.example.campusevent.model.Event;
import com.example.campusevent.model.EventStatus;
import com.example.campusevent.repository.EventRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class EventService {
    @Autowired
    private EventRepository eventRepository;

    public List<EventDto> getAllEvents() {
        /*List<Event> lc = eventRepository.findAll();
        List<EventDto> lcdto = lc.stream()
                .map(e -> new EventDto(
                        e.getId(),
                        e.getTitle(),
                        e.getDescription(),
                        e.getLocation(),
                        e.getStartDateTime(),
                        e.getEndDateTime(),
                        e.getEventStatus()))
                .toList();
        return lcdto;*/
        return eventRepository.findAll().stream()
                .map(this::toDto)
                .toList();
    }

    public EventDto getEventById(long id) {
       /* Event e = eventRepository.findById(id);
        EventDto eDto = new EventDto(
                e.getId(),
                e.getTitle(),
                e.getDescription(),
                e.getLocation(),
                e.getStartDateTime(),
                e.getEndDateTime(),
                e.getEventStatus());
        return eDto;*/
        Event e = eventRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Evento no encontrado"));
        return toDto(e);
    }

    public List<EventDto> getEventsByTitle(String title) {
        List<Event> lc = eventRepository.findByTitle(title);
        List<EventDto> lcdto = lc.stream()
                .map(this::toDto)
                .toList();
        return lcdto;
    }

    public EventDto createEvent(EventDto eDto) {

        Event event = new Event();
        event.setTitle(eDto.title());
        event.setDescription(eDto.description());
        event.setLocation(eDto.location());
        event.setStartDateTime(eDto.startDateTime());
        event.setEndDateTime(eDto.endDateTime());
        event.setEventStatus(eDto.status() != null ? eDto.status() : EventStatus.PLANNED);

        Event saved = eventRepository.save(event);
        return toDto(saved);
    }

    public EventDto updateEvent(Long id, EventDto eDto) {
        Event existing = eventRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Evento no encontrado"));

        existing.setTitle(eDto.title());
        existing.setDescription(eDto.description());
        existing.setLocation(eDto.location());
        existing.setStartDateTime(eDto.startDateTime());
        existing.setEndDateTime(eDto.endDateTime());
        existing.setEventStatus(eDto.status() != null ? eDto.status() : EventStatus.PLANNED);


        Event updated = eventRepository.save(existing);
        return toDto(updated);
    }
    public List<EventDto> getEventsByStatus(EventStatus status) {
        return eventRepository.findByEventStatus(status).stream()
                .map(this::toDto)
                .toList();
    }

    public void deleteEvent(Long id) {
        if (!eventRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Evento no encontrado");
        }
        eventRepository.deleteById(id);
    }

    private EventDto toDto(Event e) {
        return new EventDto(
                e.getId(),
                e.getTitle(),
                e.getDescription(),
                e.getLocation(),
                e.getStartDateTime(),
                e.getEndDateTime(),
                e.getEventStatus()
        );
    }


}
