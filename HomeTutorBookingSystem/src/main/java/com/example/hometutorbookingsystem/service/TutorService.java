package com.example.hometutorbookingsystem.service;

import com.example.hometutorbookingsystem.model.Tutor;
import com.example.hometutorbookingsystem.model.TutorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TutorService {

    @Autowired
    private TutorRepository tutorRepository;

    public void addTutor(Tutor tutor) {
        tutorRepository.save(tutor);
    }

    public List<Tutor> getAllTutors() {
        return tutorRepository.findAll();
    }

    public Tutor getTutorById(Long id) {
        return tutorRepository.findById(id).orElse(null);
    }

    public void deleteTutor(Long id) {
        tutorRepository.deleteById(id);
    }

    public void updateTutor(Tutor updatedTutor) {
        tutorRepository.save(updatedTutor);
    }
}
