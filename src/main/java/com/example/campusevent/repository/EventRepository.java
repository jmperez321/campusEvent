package com.example.campusevent.repository;

import com.example.campusevent.model.Event;
import com.example.campusevent.model.EventStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EventRepository extends JpaRepository<Event, Long> {

    List<Event> findByTitle(String title);
    List<Event> findByEventStatus(EventStatus eventStatus);

}
