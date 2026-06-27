package pl.zpo.vet.service;

import org.springframework.stereotype.Service;
import pl.zpo.vet.model.Doctor;
import pl.zpo.vet.model.Visit;
import pl.zpo.vet.repository.DoctorRepository;
import pl.zpo.vet.repository.VisitRepository;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class VisitService {

    private final VisitRepository visitRepository;
    private final DoctorRepository doctorRepository;

    public VisitService(VisitRepository visitRepository, DoctorRepository doctorRepository) {
        this.visitRepository = visitRepository;
        this.doctorRepository = doctorRepository;
    }

    public List<Visit> getAllVisits() {
        return visitRepository.findAll();
    }

    public Visit addVisit(String ownerName, String petName, Long doctorId, LocalDateTime startTime, LocalDateTime endTime) {
        if (!endTime.isAfter(startTime)) {
            throw new RuntimeException("Koniec wizyty musi być później niż początek wizyty");
        }

        Doctor doctor = doctorRepository.findById(doctorId)
                .orElseThrow(() -> new RuntimeException("Nie znaleziono lekarza"));

        List<Visit> collidingVisits = visitRepository.findByDoctorIdAndStartTimeLessThanAndEndTimeGreaterThan(
                doctorId,
                endTime,
                startTime
        );

        if (!collidingVisits.isEmpty()) {
            throw new RuntimeException("Wybrany lekarz ma już wizytę w tym terminie");
        }

        Visit visit = new Visit(ownerName, petName, startTime, endTime, doctor);

        return visitRepository.save(visit);
    }
    public List<Visit> getVisitsByOwnerName(String ownerName) {
        return visitRepository.findByOwnerName(ownerName);
    }
}