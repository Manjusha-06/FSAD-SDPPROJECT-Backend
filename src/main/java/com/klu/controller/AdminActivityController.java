package com.klu.controller;

import com.klu.model.Activity;
import com.klu.repo.ActivityRepo;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/admin/activities")
@CrossOrigin(origins = "http://localhost:5173")
public class AdminActivityController {

    private final ActivityRepo repo;

    public AdminActivityController(ActivityRepo repo) {
        this.repo = repo;
    }

    @GetMapping
    public ResponseEntity<List<Activity>> getAllActivities() {
        return ResponseEntity.ok(repo.findAll());
    }

    @PostMapping
    public ResponseEntity<?> addActivity(@RequestBody Activity activity) {
        Activity saved = repo.save(activity);
        return ResponseEntity.ok(saved);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateActivity(@PathVariable Long id, @RequestBody Activity updated) {
        Activity activity = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Activity not found"));

        activity.setTitle(updated.getTitle());
        activity.setDescription(updated.getDescription());
        activity.setDate(updated.getDate());

        Activity saved = repo.save(activity);
        return ResponseEntity.ok(saved);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteActivity(@PathVariable Long id) {
        repo.deleteById(id);
        return ResponseEntity.ok(Map.of("message", "Activity Deleted Successfully"));
    }
}