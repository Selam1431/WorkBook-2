package com.pluralsight.demo.internship.controller;

import com.pluralsight.demo.internship.model.Internship;
import com.pluralsight.demo.internship.service.InternshipService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.http.HttpStatus;
import java.util.Map;

import java.util.List;

@RestController
@RequestMapping("/api/internships")
@CrossOrigin(origins = "*") // Allow frontend to connect
public class InternshipController {

    private final InternshipService internshipService;

    public InternshipController(InternshipService internshipService) {
        this.internshipService = internshipService;
    }

    @GetMapping
    public ResponseEntity<List<Internship>> getAllInternships() {
        List<Internship> internships = internshipService.getAllInternships();
        return ResponseEntity.ok(internships);
    }

    @GetMapping("/published")
    public ResponseEntity<List<Internship>> getPublishedInternships() {
        List<Internship> internships = internshipService.getPublishedInternships();
        return ResponseEntity.ok(internships);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Internship> getInternshipById(@PathVariable Long id) {
        // Intentional flaw: no try-catch, lets RuntimeException bubble up
        Internship internship = internshipService.getInternshipById(id);
        return ResponseEntity.ok(internship);
    }

    @PostMapping
    public ResponseEntity<Internship> createInternship(@RequestBody Internship internship) {
        // Intentional flaw: returns 200 OK instead of 201 CREATED
        Internship created = internshipService.createInternship(internship);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Internship> updateInternship(
            @PathVariable Long id,
            @RequestBody Internship internship) {
        Internship updated = internshipService.updateInternship(id, internship);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteInternship(@PathVariable Long id) {
        internshipService.deleteInternship(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/search")
    public ResponseEntity<List<Internship>> searchInternships(
            @RequestParam(required = false) String title,
            @RequestParam(required = false) String company,
            @RequestParam(required = false) String location) {
        List<Internship> internships = internshipService.searchInternships(title, company, location);

        return ResponseEntity.ok(internships);
    }
    @PatchMapping("/{id}/published")
    public ResponseEntity<Internship> updatePublishedStatus(
            @PathVariable Long id,
            @RequestBody Map<String, Boolean> body) {
        Boolean published = body.get("published");

        if (published == null) {
            return ResponseEntity.badRequest().build();

        }
        Internship updated = internshipService.updatePublishedStatus(id, published);

        return ResponseEntity.ok(updated);
    }


}
