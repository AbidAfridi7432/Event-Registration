package com.abid.eventRegistrationSystem.Dtos;

import com.abid.eventRegistrationSystem.Enum.RegistrationStatus;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class RegistrationResponseDto {

    private Long registrationId;

    private String participantName;

    private String eventName;

    private RegistrationStatus status;
}
