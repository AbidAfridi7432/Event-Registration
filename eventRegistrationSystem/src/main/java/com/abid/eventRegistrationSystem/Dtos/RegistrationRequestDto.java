package com.abid.eventRegistrationSystem.Dtos;

import com.abid.eventRegistrationSystem.Enum.EventStatus;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;

@Data
@Builder
public class RegistrationRequestDto{

    private Long id;

    private String eventName;

    private String location;

    private LocalDate eventDate;

    private Integer totalSeats;

    private Integer availableSeats;

    private EventStatus status;
}
