package com.clinic.controller;

import com.clinic.entity.Prescription;
import com.clinic.service.PrescriptionService;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/prescriptions")
public class PrescriptionController {
    private final PrescriptionService repo;
    public PrescriptionController(PrescriptionService repo){ this.repo = repo; }

    @PostMapping
    public ResponseEntity<?> savePrescription(@RequestHeader(value="Authorization", required=false) String token,
                                              @Validated @RequestBody Prescription p) {
        // token validation omitted for brevity
        var saved = repo.save(p);
        return ResponseEntity.status(201).body(saved);
    }
}
