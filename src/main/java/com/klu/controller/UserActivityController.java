package com.klu.controller;

import com.klu.model.Activity;
import com.klu.model.Registration;
import com.klu.repo.ActivityRepo;
import com.klu.repo.RegistrationRepo;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/user/activities")
@CrossOrigin(origins = "http://localhost:5173")
public class UserActivityController {

    private final ActivityRepo activityRepo;
    private final RegistrationRepo registrationRepo;

    public UserActivityController(ActivityRepo activityRepo, RegistrationRepo registrationRepo) {
        this.activityRepo = activityRepo;
        this.registrationRepo = registrationRepo;
    }

    @GetMapping
    public ResponseEntity<List<Activity>> getAllActivities() {
        return ResponseEntity.ok(activityRepo.findAll());
    }

    @GetMapping("/my")
    public ResponseEntity<List<Activity>> myActivities(Authentication auth) {
        if (auth == null || auth.getName() == null) {
            return ResponseEntity.status(401).build();
        }

        String username = auth.getName();
        List<Registration> registrations = registrationRepo.findByUsername(username);
        List<Activity> myActivities = new ArrayList<>();

        for (Registration reg : registrations) {
            activityRepo.findById(reg.getActivityId()).ifPresent(myActivities::add);
        }

        return ResponseEntity.ok(myActivities);
    }

    @PostMapping("/register/{id}")
    public ResponseEntity<Map<String, String>> register(@PathVariable Long id, Authentication auth) {
        if (auth == null || auth.getName() == null) {
            return ResponseEntity.status(401).body(Map.of("message", "Unauthorized"));
        }

        String username = auth.getName();

        Activity activity = activityRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Activity not found"));

        boolean alreadyRegistered = registrationRepo.existsByUsernameAndActivityId(username, activity.getId());
        if (alreadyRegistered) {
            return ResponseEntity.ok(Map.of("message", "Already registered"));
        }

        Registration registration = new Registration();
        registration.setUsername(username);
        registration.setActivityId(activity.getId());

        registrationRepo.save(registration);

        return ResponseEntity.ok(Map.of("message", "Registered Successfully"));
    }
}