package pl.zpo.vet.controller;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import pl.zpo.vet.service.DoctorService;
import pl.zpo.vet.service.VisitService;

import java.security.Principal;
import java.time.LocalDateTime;

@Controller
public class UserPanelController {

    private final VisitService visitService;
    private final DoctorService doctorService;

    public UserPanelController(VisitService visitService, DoctorService doctorService) {
        this.visitService = visitService;
        this.doctorService = doctorService;
    }

    @GetMapping("/user/panel")
    public String userPanel(Model model, Principal principal) {
        model.addAttribute("username", principal.getName());
        return "user-panel";
    }

    @GetMapping("/user/visits")
    public String userVisits(Model model, Principal principal) {
        model.addAttribute("visits", visitService.getVisitsByOwnerName(principal.getName()));
        model.addAttribute("username", principal.getName());
        return "user-visits";
    }

    @GetMapping("/user/visits/new")
    public String showUserVisitForm(Model model, Principal principal) {
        model.addAttribute("doctors", doctorService.getAllDoctors());
        model.addAttribute("username", principal.getName());
        return "user-visit-form";
    }

    @PostMapping("/user/visits")
    public String addUserVisit(
            @RequestParam String petName,
            @RequestParam Long doctorId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime startTime,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime endTime,
            Principal principal,
            Model model
    ) {
        try {
            visitService.addVisit(principal.getName(), petName, doctorId, startTime, endTime);
            return "redirect:/user/visits";
        } catch (RuntimeException exception) {
            model.addAttribute("doctors", doctorService.getAllDoctors());
            model.addAttribute("username", principal.getName());
            model.addAttribute("error", exception.getMessage());
            return "user-visit-form";
        }
    }
}