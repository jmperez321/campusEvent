package com.example.campusevent.controller.rest;

import com.example.campusevent.dto.RegistrationDto;
import com.example.campusevent.service.RegistrationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(RegistrationResource.REGISTRATIONS)
public class RegistrationResource {

    public static final String REGISTRATIONS = "/api/v1/registrations";

    @Autowired
    private RegistrationService registrationService;

    @GetMapping
    public ResponseEntity<List<RegistrationDto>> getRegistrations(
            @RequestParam(name = "eventId", required = false) Long eventId,
            @RequestParam(name = "participantId", required = false) Long participantId) {

        if (eventId != null) {
            return ResponseEntity.ok(registrationService.getRegistrationsByEventId(eventId));
        }
        if (participantId != null) {
            return ResponseEntity.ok(registrationService.getRegistrationsByParticipantId(participantId));
        }
        return ResponseEntity.ok(registrationService.getAllRegistrations());
    }

    @GetMapping("/{id}")
    public ResponseEntity<RegistrationDto> getRegistrationById(@PathVariable("id") Long id) {
        return ResponseEntity.ok(registrationService.getRegistrationById(id));
    }

    @PostMapping
    public ResponseEntity<RegistrationDto> createRegistration(@RequestBody RegistrationDto rDto) {
        RegistrationDto created = registrationService.createRegistration(rDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<RegistrationDto> updateRegistration(@PathVariable("id") Long id,
                                                              @RequestBody RegistrationDto rDto) {
        return ResponseEntity.ok(registrationService.updateRegistration(id, rDto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRegistration(@PathVariable("id") Long id) {
        registrationService.deleteRegistration(id);
        return ResponseEntity.noContent().build();
    }
}