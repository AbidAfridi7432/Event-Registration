package com.abid.eventRegistrationSystem.controller;


import com.abid.eventRegistrationSystem.Entity.Registration;
import com.abid.eventRegistrationSystem.service.RegistrationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/")
public class RegistrationController {

    @Autowired
   private RegistrationService registrationService;

    @GetMapping("registration")
  public ResponseEntity<List<Registration>> getRegistration(){

    return new ResponseEntity<>(registrationService.getAllRegistration(), HttpStatus.OK);

    }

@GetMapping("registration/{id}")
    public ResponseEntity<Registration> getRegistrationById(@PathVariable long id){

        Registration registration = registrationService.getRegistrationById(id);

        if (registration != null){

            return new ResponseEntity<>(registration,HttpStatus.OK);

            }else
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }


        @PostMapping("registration/{id}")
    public ResponseEntity<?> addRegistration( @RequestBody Registration registration){

        try {
            Registration saveRegistration = registrationService.addRegistration(registration);
            return new ResponseEntity<>(saveRegistration, HttpStatus.OK);
        }catch (Exception e){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        }

        @DeleteMapping("registration/{id}")
    public ResponseEntity<String> deleteRegistration(@PathVariable long id){

        Registration registration = registrationService.getRegistrationById(id);

        if (registration != null){
        registrationService.deleteRegistrationById(id);
        return new ResponseEntity<>("Deleted", HttpStatus.OK);

        }else
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);

        }
}

