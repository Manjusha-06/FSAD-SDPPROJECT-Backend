package com.klu.controller;

import com.klu.model.Activity;
import com.klu.repo.ActivityRepo;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/activities")
@CrossOrigin(origins = "http://localhost:5173")
public class ActivityController {

    private final ActivityRepo repo;

    public ActivityController(ActivityRepo repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<Activity> getAllActivities() {
        return repo.findAll();
    }
}