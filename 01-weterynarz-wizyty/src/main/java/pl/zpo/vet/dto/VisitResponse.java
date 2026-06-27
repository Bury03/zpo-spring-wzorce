package pl.zpo.vet.dto;

import pl.zpo.vet.model.Visit;

import java.time.LocalDateTime;

public record VisitResponse(
        Long id,
        String ownerName,
        String petName,
        String doctorName,
        LocalDateTime startTime,
        LocalDateTime endTime
) {

    public static VisitResponse fromVisit(Visit visit) {
        return new VisitResponse(
                visit.getId(),
                visit.getOwnerName(),
                visit.getPetName(),
                visit.getDoctor().getName(),
                visit.getStartTime(),
                visit.getEndTime()
        );
    }
}