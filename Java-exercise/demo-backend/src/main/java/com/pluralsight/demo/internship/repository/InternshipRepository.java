package com.pluralsight.demo.internship.repository;

import com.pluralsight.demo.internship.model.Internship;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

@Repository
public interface InternshipRepository
        extends JpaRepository<Internship, Long> {
    List<Internship> findByPublishedTrue();

    //job title
    List<Internship> findByTitleContainingIgnoreCase(String titel);

    // by company
    List<Internship> findByCompanyContainingIgnoreCase(String company);

    // by location
    List<Internship> findByLocationContainingIgnoreCase(String location);

    // Search using multiple optional filters
    @Query("""
    SELECT i FROM Internship i
    WHERE (:title IS NULL OR
           LOWER(i.title) LIKE LOWER(CONCAT('%', :title, '%')))
    AND (:company IS NULL OR
           LOWER(i.company) LIKE LOWER(CONCAT('%', :company, '%')))
    AND (:location IS NULL OR
           LOWER(i.location) LIKE LOWER(CONCAT('%', :location, '%')))
    """)
    List<Internship> searchInternships(
            @Param("title") String title,
            @Param("company") String company,
            @Param("location") String location
    );

}
