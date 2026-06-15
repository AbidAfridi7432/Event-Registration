package com.abid.eventRegistrationSystem.Dtos;


import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
public class ChangePasswordRequest {

    private String oldPassword;
    private String newPassword;

}



