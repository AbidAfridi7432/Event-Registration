package com.abid.eventRegistrationSystem.repo;

import com.abid.eventRegistrationSystem.Entity.Registration;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RegistrationRepo extends JpaRepository<Registration, Long> {
}
