package edu.unimagdalena.lms.services;

import edu.unimagdalena.lms.entities.InstructorProfile;
import edu.unimagdalena.lms.repositories.InstructorProfileRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
public class InstructorProfileService {

    private final InstructorProfileRepository repository;

    public InstructorProfileService(InstructorProfileRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public InstructorProfile createProfile(InstructorProfile profile) {
        // En un caso real, validarías que el 'instructor' no sea nulo.
        return repository.save(profile);
    }

    public InstructorProfile getProfileById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Perfil no encontrado"));
    }

    @Transactional
    public void deleteProfile(Long id) {
        repository.deleteById(id);
    }
}
