package com.abid.eventRegistrationSystem.service;


import com.abid.eventRegistrationSystem.Entity.Participant;
import com.abid.eventRegistrationSystem.repo.ParticipantRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@Service
public class ParticipantService {


    @Autowired
    private ParticipantRepo participantRepo;

    public List<Participant> getAllParticiants() {
        return participantRepo.findAll();
    }


    public Participant getParticipantById(@PathVariable long id) {
        return participantRepo.findById(id).orElse(null);
    }

    public Participant addParticipant(@RequestBody Participant participant) {
        return participantRepo.save(participant);
    }

    public void deleteParticipantById(long id) {
        participantRepo.deleteById(id);
    }

    public Participant updateParticipant(@PathVariable long id,  Participant updateParticipant) {

        Participant existingParticipant = participantRepo.findById(id).orElse(null);
        if (existingParticipant != null) {
            existingParticipant.setFullName(updateParticipant.getFullName());
            existingParticipant.setId(updateParticipant.getId());
            existingParticipant.setEmail(updateParticipant.getEmail());
            existingParticipant.setPhone(updateParticipant.getPhone());

            return participantRepo.save(existingParticipant);

        }
        return null;
    }
}
