package edu.unimagdalena.lms.repositories;

import edu.unimagdalena.lms.entities.Assentment;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.testcontainers.junit.jupiter.Testcontainers;

import static org.junit.jupiter.api.Assertions.*;

import java.time.Instant;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
@Testcontainers
class AssentmentRepositoryTest {

    @Autowired
    private AssentmentRepository repository;

    @Test
    void shouldSaveAndFindAssentment() {
       
        Assentment a = new Assentment();
        a.setTakenAt(Instant.now());
        Assentment saved = repository.save(a);
        assertNotNull(saved.getId(), "El ID no debería ser nulo");
        assertEquals(1, repository.count(), "Debería haber un registro en la BD");
    }
}