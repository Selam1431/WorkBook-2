package com.pluralsight.demo.internship.service;

import com.pluralsight.demo.internship.model.Internship;
import com.pluralsight.demo.internship.repository.InternshipRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class InternshipService {

    private final InternshipRepository internshipRepository;
    
    @Value("${internships.auto-publish}")
    private boolean autoPublish;

    public InternshipService(InternshipRepository internshipRepository) {
        this.internshipRepository = internshipRepository;
    }

    public List<Internship> getAllInternships() {

        return internshipRepository.findAll();

    }
    public List<Internship> getPublishedInternships() {
        return internshipRepository.findByPublishedTrue();
    }


    public Internship getInternshipById(Long id) {
        // Intentional flaw: throws RuntimeException instead of proper exception
        return internshipRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Internship not found with id: " + id));
    }
    public List<Internship> searchByTitle(String title) {
        return internshipRepository.findByTitleContainingIgnoreCase(title);
    }

    public List<Internship> searchByCompany(String company) {
        return internshipRepository.findByCompanyContainingIgnoreCase(company);
    }

    public List<Internship> searchByLocation(String location) {
        return internshipRepository.findByLocationContainingIgnoreCase(location);
    }

    public List<Internship> searchInternships(String title, String company, String location) {
        return internshipRepository.searchInternships(title, company, location);
    }

    public Internship createInternship(Internship internship) {
        // Apply auto-publish config
        if (autoPublish) {
            internship.setPublished(true);
        }
        return internshipRepository.save(internship);
    }

    public Internship updateInternship(Long id, Internship updatedInternship) {
        Internship existing = getInternshipById(id);
        existing.setTitle(updatedInternship.getTitle());
        existing.setCompany(updatedInternship.getCompany());
        existing.setDescription(updatedInternship.getDescription());
        existing.setLocation(updatedInternship.getLocation());
        existing.setPublished(updatedInternship.isPublished());
        return internshipRepository.save(existing);
    }

    public void deleteInternship(Long id) {
        internshipRepository.deleteById(id);
    }

    public Internship updatePublishedStatus(Long id, boolean published) {
        Internship internship = getInternshipById(id);
        internship.setPublished(published);
        return internshipRepository.save(internship);
    }

}
