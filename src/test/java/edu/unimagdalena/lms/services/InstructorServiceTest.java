package edu.unimagdalena.lms.services;

import edu.unimagdalena.lms.entities.Instructor;
import edu.unimagdalena.lms.repositories.InstructorRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;


import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;
@ExtendWith(MockitoExtension.class)

class InstructorServiceTest {

    @Mock
    private InstructorRepository repo;

    @InjectMocks
    private InstructorService service;

    @Test
    void testGuardarInstructor() {
        Instructor i = Instructor.builder().fullName("Profe").build();
        when(repo.save(any(Instructor.class))).thenReturn(i);
        Instructor resultado = service.saveInstructor(i);
        assertEquals("Profe", resultado.getFullName());
        verify(repo, times(1)).save(i);
    }
}
