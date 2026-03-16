package edu.unimagdalena.lms.services;

import edu.unimagdalena.lms.entities.Assentment;
import edu.unimagdalena.lms.repositories.AssentmentRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;

@Service
public class AssentmentService {

    private final AssentmentRepository repository;

    public AssentmentService(AssentmentRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public Assentment saveAssessment(Assentment assessment) {
        assessment.setTakenAt(Instant.now());
        return repository.save(assessment);
    }

    public List<Assentment> getAssessmentsByCourse(Long courseId) {
        return repository.findByCourseId(courseId);
    }

}