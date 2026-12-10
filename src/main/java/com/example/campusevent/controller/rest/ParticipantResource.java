package com.example.campusevent.controller.rest;


import com.example.campusevent.dto.ParticipantDto;
import com.example.campusevent.service.ParticipantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(ParticipantResource.PARTICIPANTS)

public class ParticipantResource {
    public static final String PARTICIPANTS = "/api/v1/participants";

    @Autowired
    private ParticipantService participantService;

    @GetMapping
    public ResponseEntity<List<ParticipantDto>> getParticipants(@RequestParam(name = "name", required = false) String name) {
        if (name != null && !name.isBlank()) {
            return ResponseEntity.ok(participantService.getParticipantsByName(name));
        } else {
            return ResponseEntity.ok(participantService.getAllParticipants());
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<ParticipantDto> getParticipantById(@PathVariable("id") Long id) {
        ParticipantDto dto = participantService.getParticipantById(id);
        return ResponseEntity.ok(dto);
    }

    @PostMapping
    public ResponseEntity<ParticipantDto> createParticipant(@RequestBody ParticipantDto participantDto) {
        ParticipantDto eDto = participantService.createParticipant(participantDto);
        return ResponseEntity.ok(eDto);

    }
    @PutMapping("/{id}")
    public ResponseEntity<ParticipantDto> updateParticipant(@PathVariable("id") Long id, @RequestBody ParticipantDto participantDto) {
        ParticipantDto eDto = participantService.updateParticipant(id, participantDto);
        return ResponseEntity.ok(eDto);
    }
    
    @DeleteMapping("/{id}")
    public void deleteParticipant(@PathVariable("id") Long id) {
        participantService.deleteParticipant(id);
    }


}
