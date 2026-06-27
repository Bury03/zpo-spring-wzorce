package pl.zpo.vet.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.zpo.vet.model.Doctor;

public interface DoctorRepository extends JpaRepository<Doctor, Long> {
}