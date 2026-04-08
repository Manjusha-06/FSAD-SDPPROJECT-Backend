package com.klu.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/user")
@CrossOrigin(origins = "http://localhost:5173")
public class UserController {

    @GetMapping("/dashboard")
    public Map<String, Object> userDashboard() {
        Map<String, Object> data = new HashMap<>();
        data.put("registeredActivities", 3);
        data.put("upcomingEvents", 4);
        data.put("notifications", 2);
        return data;
    }

    @GetMapping("/profile")
    public String userProfile() {
        return "User Profile";
    }
}