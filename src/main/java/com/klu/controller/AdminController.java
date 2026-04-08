package com.klu.controller;

import java.util.HashMap;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.klu.repo.ActivityRepo;           // ← Your ActivityRepo
import com.klu.repo.RegistrationRepo;         // ← Your RegistryRepo

@RestController
@RequestMapping("/api/admin")
@CrossOrigin(origins = "http://localhost:5173")
public class AdminController {

    @Autowired
    private ActivityRepo activityRepo;      // ← ActivityRepo
    
    @Autowired
    private RegistrationRepo registryRepo;      // ← RegistryRepo

    @GetMapping("/dashboard")
    public Map<String, Object> adminDashboard() {
        Map<String, Object> data = new HashMap<>();
        data.put("totalActivities", activityRepo.count());
        data.put("totalRegistrations", registryRepo.count());
        data.put("upcomingEvents", activityRepo.count());
        return data;
    }
}