package com.example.campusevent.mapper;

import com.example.campusevent.dto.EventDto;
import com.example.campusevent.model.Event;


import java.util.List;

public interface EventMapper {
    EventDto toDTO(Event event);
    Event toEntity(EventDto eventDto);

    List<EventDto> toDTO (List<Event> events);
}
