package com.abid.eventRegistrationSystem.controller;

import com.abid.eventRegistrationSystem.Dtos.ChangePasswordRequest;
import com.abid.eventRegistrationSystem.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserService userService;

    @PutMapping("/change-password/{userId}")
    public ResponseEntity<String> changePassword(@PathVariable Long userId, @RequestBody ChangePasswordRequest request) {

        return ResponseEntity.ok(userService.changePassword(userId, request));
    }
}
