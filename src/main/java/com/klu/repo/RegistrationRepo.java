package com.klu.repo;

import com.klu.model.Registration;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RegistrationRepo extends JpaRepository<Registration, Long> {
    List<Registration> findByUsername(String username);
    boolean existsByUsernameAndActivityId(String username, Long activityId);
}