package com.abid.eventRegistrationSystem.repo;

import com.abid.eventRegistrationSystem.Entity.Participant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ParticipantRepo extends JpaRepository<Participant, Long> {
}
