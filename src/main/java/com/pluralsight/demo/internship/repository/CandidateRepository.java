package com.pluralsight.demo.internship.repository;
import com.pluralsight.demo.internship.model.Candidate;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface CandidateRepository extends JpaRepository<Candidate, Long> {
    boolean existsByEmailIgnoreCase(String email);
    List<Candidate> findByNameContainingIgnoreCase(String name);
    Optional<Candidate> findByEmailIgnoreCase(String email);
}
