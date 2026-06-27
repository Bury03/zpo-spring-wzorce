package pl.zpo.vet.rest;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import pl.zpo.vet.dto.VisitRequest;
import pl.zpo.vet.dto.VisitResponse;
import pl.zpo.vet.model.Visit;
import pl.zpo.vet.service.VisitService;

import java.util.List;

@RestController
@RequestMapping("/api/visits")
@Tag(name = "Wizyty API", description = "Endpointy do obsługi wizyt u weterynarza")
public class VisitRestController {

    private final VisitService visitService;

    public VisitRestController(VisitService visitService) {
        this.visitService = visitService;
    }

    @GetMapping
    @Operation(summary = "Pobiera listę wszystkich wizyt")
    public List<VisitResponse> getVisits() {
        return visitService.getAllVisits()
                .stream()
                .map(VisitResponse::fromVisit)
                .toList();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Tworzy nową wizytę")
    public VisitResponse createVisit(@RequestBody VisitRequest request) {
        Visit visit = visitService.addVisit(
                request.ownerName(),
                request.petName(),
                request.doctorId(),
                request.startTime(),
                request.endTime()
        );

        return VisitResponse.fromVisit(visit);
    }
}