package pl.zpo.vet.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

import java.time.LocalDateTime;

@Entity
public class Visit {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String ownerName;
    private String petName;

    private LocalDateTime startTime;
    private LocalDateTime endTime;

    @ManyToOne
    private Doctor doctor;

    public Visit() {
    }

    public Visit(String ownerName, String petName, LocalDateTime startTime, LocalDateTime endTime, Doctor doctor) {
        this.ownerName = ownerName;
        this.petName = petName;
        this.startTime = startTime;
        this.endTime = endTime;
        this.doctor = doctor;
    }

    public Long getId() {
        return id;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public String getPetName() {
        return petName;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public LocalDateTime getEndTime() {
        return endTime;
    }

    public Doctor getDoctor() {
        return doctor;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }

    public void setPetName(String petName) {
        this.petName = petName;
    }

    public void setStartTime(LocalDateTime startTime) {
        this.startTime = startTime;
    }

    public void setEndTime(LocalDateTime endTime) {
        this.endTime = endTime;
    }

    public void setDoctor(Doctor doctor) {
        this.doctor = doctor;
    }
}