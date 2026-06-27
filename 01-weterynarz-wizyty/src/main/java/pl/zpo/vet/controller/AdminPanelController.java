package pl.zpo.vet.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import pl.zpo.vet.service.DoctorService;
import pl.zpo.vet.service.VisitService;

@Controller
public class AdminPanelController {

    private final VisitService visitService;
    private final DoctorService doctorService;

    public AdminPanelController(VisitService visitService, DoctorService doctorService) {
        this.visitService = visitService;
        this.doctorService = doctorService;
    }

    @GetMapping("/admin/panel")
    public String adminPanel() {
        return "admin-panel";
    }

    @GetMapping("/admin/visits")
    public String adminVisits(Model model) {
        model.addAttribute("visits", visitService.getAllVisits());
        return "admin-visits";
    }

    @GetMapping("/admin/doctors")
    public String adminDoctors(Model model) {
        model.addAttribute("doctors", doctorService.getAllDoctors());
        return "admin-doctors";
    }
}