package com.clinic.controller;

import com.clinic.entity.Appointment;
import com.clinic.service.AppointmentService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/appointments")
public class AppointmentController {

    private final AppointmentService service;

    public AppointmentController(AppointmentService service) { this.service = service; }

    @PostMapping
    public ResponseEntity<?> book(@RequestBody Appointment appt) {
        var saved = service.bookAppointment(appt);
        return ResponseEntity.status(201).body(saved);
    }

    @GetMapping("/doctor/{doctorId}")
    public ResponseEntity<List<?>> getForDoctorOnDate(@PathVariable Long doctorId,
                                                      @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        var list = service.getAppointmentsForDoctorOnDate(doctorId, date);
        return ResponseEntity.ok(list);
    }
}
