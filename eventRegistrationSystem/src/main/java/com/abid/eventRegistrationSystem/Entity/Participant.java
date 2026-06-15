package com.abid.eventRegistrationSystem.Entity;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public class Participant {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

    @Column(nullable = false)
        private String fullName;

    @Column(unique = true, nullable = false)
        private String email;

    @Column(nullable = false)
        private String phone;
}
