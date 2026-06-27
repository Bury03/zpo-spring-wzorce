package pl.zpo.vet.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import pl.zpo.vet.model.Doctor;
import pl.zpo.vet.repository.DoctorRepository;
import pl.zpo.vet.repository.VisitRepository;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

@SpringBootTest(properties = {
        "spring.datasource.url=jdbc:h2:mem:testdb;DB_CLOSE_DELAY=-1",
        "spring.jpa.hibernate.ddl-auto=create-drop"
})
class VisitServiceTest {

    @Autowired
    private VisitService visitService;

    @Autowired
    private DoctorRepository doctorRepository;

    @Autowired
    private VisitRepository visitRepository;

    private Doctor doctor;

    @BeforeEach
    void setUp() {
        visitRepository.deleteAll();
        doctorRepository.deleteAll();

        doctor = new Doctor("Jan Kowalski", "Chirurgia");
        doctor = doctorRepository.save(doctor);
    }

    @Test
    void shouldBlockCollidingVisit() {
        LocalDateTime startTime = LocalDateTime.of(2026, 7, 1, 10, 0);
        LocalDateTime endTime = LocalDateTime.of(2026, 7, 1, 10, 30);

        visitService.addVisit("Adam Nowak", "Reksio", doctor.getId(), startTime, endTime);

        RuntimeException exception = assertThrows(RuntimeException.class, () ->
                visitService.addVisit(
                        "Anna Kowalska",
                        "Burek",
                        doctor.getId(),
                        LocalDateTime.of(2026, 7, 1, 10, 15),
                        LocalDateTime.of(2026, 7, 1, 10, 45)
                )
        );

        assertEquals("Wybrany lekarz ma już wizytę w tym terminie", exception.getMessage());
        assertEquals(1, visitRepository.findAll().size());
    }

    @Test
    void shouldAllowVisitAfterPreviousVisit() {
        LocalDateTime startTime = LocalDateTime.of(2026, 7, 1, 10, 0);
        LocalDateTime endTime = LocalDateTime.of(2026, 7, 1, 10, 30);

        visitService.addVisit("Adam Nowak", "Reksio", doctor.getId(), startTime, endTime);

        visitService.addVisit(
                "Anna Kowalska",
                "Burek",
                doctor.getId(),
                LocalDateTime.of(2026, 7, 1, 10, 30),
                LocalDateTime.of(2026, 7, 1, 11, 0)
        );

        assertEquals(2, visitRepository.findAll().size());
    }

    @Test
    void shouldBlockVisitWhenEndTimeIsBeforeStartTime() {
        RuntimeException exception = assertThrows(RuntimeException.class, () ->
                visitService.addVisit(
                        "Adam Nowak",
                        "Reksio",
                        doctor.getId(),
                        LocalDateTime.of(2026, 7, 1, 11, 0),
                        LocalDateTime.of(2026, 7, 1, 10, 30)
                )
        );

        assertEquals("Koniec wizyty musi być później niż początek wizyty", exception.getMessage());
        assertEquals(0, visitRepository.findAll().size());
    }
}