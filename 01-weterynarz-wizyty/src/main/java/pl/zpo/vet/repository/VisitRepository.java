package pl.zpo.vet.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.zpo.vet.model.Visit;

import java.time.LocalDateTime;
import java.util.List;

public interface VisitRepository extends JpaRepository<Visit, Long> {

    List<Visit> findByDoctorIdAndStartTimeLessThanAndEndTimeGreaterThan(
            Long doctorId,
            LocalDateTime newEndTime,
            LocalDateTime newStartTime
    );

    List<Visit> findByOwnerName(String ownerName);
}