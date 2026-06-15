package com.abid.eventRegistrationSystem.service;

import com.abid.eventRegistrationSystem.Entity.Registration;
import com.abid.eventRegistrationSystem.repo.RegistrationRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@Service
public class RegistrationService {

    @Autowired
  private RegistrationRepo registrationRepo;


    public List<Registration> getAllRegistration() {
        return registrationRepo.findAll();
    }

    public Registration getRegistrationById(@PathVariable long id) {
        return registrationRepo.findById(id).orElse(null);
    }


    public Registration addRegistration(@RequestBody Registration registration) {
        return registrationRepo.save(registration);
    }

    public void deleteRegistrationById(long id) {
        registrationRepo.deleteById(id);
    }
}
