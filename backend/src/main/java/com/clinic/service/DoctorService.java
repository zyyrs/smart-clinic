package com.clinic.service;

import com.clinic.entity.Doctor;
import com.clinic.repository.DoctorRepository;
import io.jsonwebtoken.Jwts;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DoctorService {
    private final DoctorRepository repo;
    private final TokenService tokenService;

    public DoctorService(DoctorRepository repo, TokenService tokenService) {
        this.repo = repo;
        this.tokenService = tokenService;
    }

    public List<Doctor> findAllBySpecialty(String specialty) {
        if (specialty == null) return repo.findAll();
        return repo.findBySpecialty(specialty);
    }

    public boolean validateToken(String authHeader) {
        if (authHeader == null || !authHeader.startsWith("Bearer ")) return false;
        String token = authHeader.substring(7);
        try {
            Jwts.parserBuilder().setSigningKey(tokenService.getSigningKey()).build().parseClaimsJws(token);
            return true;
        } catch (Exception ex) {
            return false;
        }
    }

    public List<String> getAvailableTimes(Long doctorId) {
        return repo.findAvailableTimesById(doctorId);
    }
}
