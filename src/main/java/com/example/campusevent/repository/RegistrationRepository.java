package com.example.campusevent.repository;

import com.example.campusevent.model.Event;
import com.example.campusevent.model.EventStatus;
import com.example.campusevent.model.Registration;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RegistrationRepository extends JpaRepository<Registration, Long> {

    boolean existsByEventIdAndParticipantId(Long eventId, Long participantId);
    List<Registration> findByEventId(Long eventId);
    List<Registration> findByParticipantId(Long participantId);

}
