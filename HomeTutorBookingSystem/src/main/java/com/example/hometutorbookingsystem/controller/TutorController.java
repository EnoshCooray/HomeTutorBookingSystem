package com.example.hometutorbookingsystem.controller;

import com.example.hometutorbookingsystem.model.Tutor;
import com.example.hometutorbookingsystem.service.TutorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class TutorController {

    @Autowired
    private TutorService tutorService;

    @GetMapping("/add-tutor")
    public String showAddTutorPage() {
        return "add-tutor";
    }

    @PostMapping("/add-tutor")
    public String addTutor(@RequestParam String name,
                           @RequestParam String phone,
                           @RequestParam String subject,
                           @RequestParam String qualification,
                           @RequestParam double hourlyRate) {
        Tutor tutor = new Tutor(name, phone, subject, qualification, hourlyRate);
        tutorService.addTutor(tutor);
        return "redirect:/view-tutors";
    }

    @GetMapping("/view-tutors")
    public String viewTutors(Model model) {
        model.addAttribute("tutors", tutorService.getAllTutors());
        return "view-tutors";
    }

    @GetMapping("/delete-tutor/{id}")
    public String deleteTutor(@PathVariable Long id) {
        tutorService.deleteTutor(id);
        return "redirect:/view-tutors";
    }

    @GetMapping("/edit-tutor/{id}")
    public String showEditTutorPage(@PathVariable Long id, Model model) {
        Tutor tutor = tutorService.getTutorById(id);
        model.addAttribute("tutor", tutor);
        return "edit-tutor";
    }

    @PostMapping("/update-tutor")
    public String updateTutor(@RequestParam Long id,
                              @RequestParam String name,
                              @RequestParam String phone,
                              @RequestParam String subject,
                              @RequestParam String qualification,
                              @RequestParam double hourlyRate) {
        Tutor tutor = new Tutor(name, phone, subject, qualification, hourlyRate);
        tutor.setId(id);
        tutorService.updateTutor(tutor);
        return "redirect:/view-tutors";
    }
}
