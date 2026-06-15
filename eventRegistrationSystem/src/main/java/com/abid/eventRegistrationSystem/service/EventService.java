package com.abid.eventRegistrationSystem.service;

import com.abid.eventRegistrationSystem.Entity.Event;
import com.abid.eventRegistrationSystem.repo.EventRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import java.time.LocalDateTime;
import java.util.List;


@Service
public class EventService {

    @Autowired
    private  EventRepo eventRepo;

    public  List<Event> getAllEvents() {
       return eventRepo.findAll();
    }


    public Event getEventById(@PathVariable long id) {
        return eventRepo.findById(id).orElse(null);
    }

    public Event createEvent(Event event) {
        return eventRepo.save(event);
    }


    public void deleteItemById(long id) {
        eventRepo.deleteById(id);
    }



    public Event updateEvent(Long id, Event updatedEvent) {

        Event existingEvent = eventRepo.findById(id).orElse(null);

        if (existingEvent != null) {

            existingEvent.setEventName(updatedEvent.getEventName());
            existingEvent.setLocation(updatedEvent.getLocation());
            existingEvent.setEventDate(updatedEvent.getEventDate());
            existingEvent.setTotalSeats(updatedEvent.getTotalSeats());
            existingEvent.setAvailableSeats(updatedEvent.getAvailableSeats());
            existingEvent.setStatus(updatedEvent.getStatus());
            existingEvent.setUpdatedAt(LocalDateTime.now());

            return eventRepo.save(existingEvent);
        }

        return null;
    }
}
