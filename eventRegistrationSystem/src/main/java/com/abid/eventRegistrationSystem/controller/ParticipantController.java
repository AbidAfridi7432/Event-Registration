package com.abid.eventRegistrationSystem.controller;


import com.abid.eventRegistrationSystem.Entity.Participant;
import com.abid.eventRegistrationSystem.service.ParticipantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/")
public class ParticipantController {

    @Autowired
    private ParticipantService participantService;


    @GetMapping("participant")
    public ResponseEntity<List<Participant>> getParticipant() {

        return new ResponseEntity<>
                (participantService.getAllParticiants(),
                        HttpStatus.OK);

    }

    @GetMapping("participant/{id}")
    public ResponseEntity<Participant> getParticipantsById(@PathVariable long id) {

        Participant participant = participantService.getParticipantById(id);

        if (participant != null)

            return new ResponseEntity<>(participant, HttpStatus.OK);
        else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @PostMapping("participant")
    public ResponseEntity<?> addParticipant(@RequestBody Participant participant) {

        try {

            Participant saveParticipant = participantService.addParticipant(participant);
            return new ResponseEntity<>(saveParticipant, HttpStatus.CREATED);

        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @PutMapping("participant/{id}")
    public ResponseEntity<?> updateParticipant(@PathVariable long id, @RequestBody Participant participant) {

        Participant updateParticipant = participantService.updateParticipant(id,participant);

        if (updateParticipant != null) {
            return new ResponseEntity<>(updateParticipant, HttpStatus.OK);

        } else
            return new ResponseEntity<>("Not Updated", HttpStatus.INTERNAL_SERVER_ERROR);

    }


    @DeleteMapping("participant/{id}")
    public ResponseEntity<String> deleteParticipant(@PathVariable long id) {

        Participant participant = participantService.getParticipantById(id);

        if (participant != null) {

            participantService.deleteParticipantById(id);
            return new ResponseEntity<>("Deleted", HttpStatus.OK);

        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}



