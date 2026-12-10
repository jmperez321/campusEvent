package com.example.campusevent.controller.rest;

import com.example.campusevent.dto.EventDto;
import com.example.campusevent.model.EventStatus;
import com.example.campusevent.service.EventService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(EventResource.EVENTS)

public class EventResource {
    public static final String EVENTS = "/api/v1/events";

    @Autowired
    private EventService eventService;

    @GetMapping
    public ResponseEntity<List<EventDto>> getEvents(
            @RequestParam(name = "title", required = false) String title,
            @RequestParam(name = "status", required = false) EventStatus status) {

        if (title != null && !title.isBlank()) {
            return ResponseEntity.ok(eventService.getEventsByTitle(title));
        }
        if (status != null) {
            return ResponseEntity.ok(eventService.getEventsByStatus(status));
        }
        return ResponseEntity.ok(eventService.getAllEvents());
    }


    @GetMapping("/{id}")
    public ResponseEntity<EventDto> getEventById(@PathVariable("id") Long id) {
        EventDto dto = eventService.getEventById(id);
        return ResponseEntity.ok(dto);
    }



    @PostMapping
    public ResponseEntity<EventDto> createEvent(@RequestBody EventDto eventDto) {
        EventDto eDto = eventService.createEvent(eventDto);
        return ResponseEntity.ok(eDto);

    }
    @PutMapping("/{id}")
    public ResponseEntity<EventDto> updateEvent(
            @PathVariable("id") Long id,
            @RequestBody EventDto eventDto) {

        EventDto eDto = eventService.updateEvent(id, eventDto);
        return ResponseEntity.ok(eDto);
    }
    
    @DeleteMapping("/{id}")
    public void deleteEvent(@PathVariable("id") Long id) {
        eventService.deleteEvent(id);
    }


}
