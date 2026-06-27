package pl.zpo.vet.controller;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import pl.zpo.vet.service.DoctorService;
import pl.zpo.vet.service.VisitService;

import java.time.LocalDateTime;

@Controller
public class VisitController {

    private final VisitService visitService;
    private final DoctorService doctorService;

    public VisitController(VisitService visitService, DoctorService doctorService) {
        this.visitService = visitService;
        this.doctorService = doctorService;
    }

    @GetMapping("/visits")
    public String showVisits(Model model) {
        model.addAttribute("visits", visitService.getAllVisits());
        return "visits";
    }

    @GetMapping("/visits/new")
    public String showVisitForm(Model model) {
        model.addAttribute("doctors", doctorService.getAllDoctors());
        return "visit-form";
    }

    @PostMapping("/visits")
    public String addVisit(
            @RequestParam String ownerName,
            @RequestParam String petName,
            @RequestParam Long doctorId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime startTime,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime endTime,
            Model model
    ) {
        try {
            visitService.addVisit(ownerName, petName, doctorId, startTime, endTime);
            return "redirect:/visits";
        } catch (RuntimeException exception) {
            model.addAttribute("doctors", doctorService.getAllDoctors());
            model.addAttribute("error", exception.getMessage());
            return "visit-form";
        }
    }
}