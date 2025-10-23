package com.clinic.service;

import com.clinic.entity.Prescription;
import com.clinic.repository.PrescriptionRepository;
import org.springframework.stereotype.Service;

@Service
public class PrescriptionService {
    private final PrescriptionRepository repo;
    public PrescriptionService(PrescriptionRepository repo){ this.repo = repo;}
    public Prescription save(Prescription p){ return repo.save(p);}
}
