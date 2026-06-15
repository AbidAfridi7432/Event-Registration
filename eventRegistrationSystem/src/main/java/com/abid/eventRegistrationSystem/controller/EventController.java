package com.abid.eventRegistrationSystem.controller;

import com.abid.eventRegistrationSystem.Dtos.EventRequestDto;
import com.abid.eventRegistrationSystem.Entity.Event;
import com.abid.eventRegistrationSystem.service.EventService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/")
public class EventController {

    @Autowired
    private EventService eventService;

    @GetMapping("event")
    public ResponseEntity<List<Event>> getAllEvent() {

        return new ResponseEntity<>(eventService.getAllEvents(), HttpStatus.OK);
    }


    @GetMapping("event/{id}")
    public ResponseEntity<Event> getEventById(@PathVariable long id) {

        Event event = eventService.getEventById(id);

        if (event != null)
            return new ResponseEntity<>(event, HttpStatus.OK);
        else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }


    @PostMapping("event")

    public ResponseEntity<?> createEvent(@RequestBody Event event){

        try {
            Event saveEvent = eventService.createEvent(event);
                return new ResponseEntity<>(saveEvent, HttpStatus.CREATED);

            }catch (Exception e){
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);

        }
    }


    @PutMapping("event/{id}")
    public ResponseEntity<?> updateEvent(@PathVariable long id, @RequestBody Event event){

        Event updateEvent = eventService.updateEvent(id, event);

        if (updateEvent != null){
            return new ResponseEntity<>(updateEvent, HttpStatus.OK);
        }else
            return new ResponseEntity<>("Not Updated", HttpStatus.INTERNAL_SERVER_ERROR);
    }


    @DeleteMapping("event/{id}")
    public ResponseEntity<String> deleteEvent(@PathVariable long id) {

      Event event = eventService.getEventById(id);

        if(event != null){

            eventService.deleteItemById(id);
            return new ResponseEntity<>("Deleted", HttpStatus.OK);
        }else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
      }

    }






