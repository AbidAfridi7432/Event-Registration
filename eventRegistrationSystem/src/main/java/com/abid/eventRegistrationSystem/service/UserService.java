package com.abid.eventRegistrationSystem.service;

import com.abid.eventRegistrationSystem.Dtos.ChangePasswordRequest;
import com.abid.eventRegistrationSystem.Entity.User;
import com.abid.eventRegistrationSystem.repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepo userRepository;

    public String changePassword(Long userId, ChangePasswordRequest request) {

        User user = userRepository.findById(userId).orElse(null);

        if (user == null) {
            return "User Not Found";
        }

        if (!user.getPassword().equals(request.getOldPassword())) {
            return "Old Password Incorrect";
        }

        user.setPassword(request.getNewPassword());

        userRepository.save(user);

        return "Password Changed Successfully";
    }
}
