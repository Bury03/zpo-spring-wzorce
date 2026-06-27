package pl.zpo.vet.dto;

import java.time.LocalDateTime;

public record VisitRequest(
        String ownerName,
        String petName,
        Long doctorId,
        LocalDateTime startTime,
        LocalDateTime endTime
) {
}