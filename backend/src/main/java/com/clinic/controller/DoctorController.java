package com.clinic.controller;

import com.clinic.entity.Doctor;
import com.clinic.service.DoctorService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/doctors")
public class DoctorController {

    private final DoctorService service;

    public DoctorController(DoctorService service) { this.service = service; }

    @GetMapping
    public ResponseEntity<List<Doctor>> getDoctors(@RequestParam(required = false) String specialty) {
        List<Doctor> list = service.findAllBySpecialty(specialty);
        return ResponseEntity.ok(list);
    }

    @GetMapping("/availability/{id}")
    public ResponseEntity<?> getAvailability(@PathVariable Long id, @RequestHeader(value="Authorization", required=false) String token) {
        if (!service.validateToken(token)) {
            return ResponseEntity.status(401).body("Invalid token");
        }
        var result = service.getAvailableTimes(id);
        if (result == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(result);
    }
}
