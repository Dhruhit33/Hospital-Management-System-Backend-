package com.example.me.HostelMenagement.controller;

import com.example.me.HostelMenagement.dto.AppointmentResponseDto;
import com.example.me.HostelMenagement.dto.DoctorDto;
import com.example.me.HostelMenagement.entity.User;
import com.example.me.HostelMenagement.service.AppointmentService;
import com.example.me.HostelMenagement.service.DoctorService;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/doctor")

public class DoctorController {
    private final DoctorService doctorService;
    private final AppointmentService appointmentService;

    @GetMapping
    public ResponseEntity<List<DoctorDto>> getAllDoctors() {
        return ResponseEntity.ok(doctorService.getAllDoctors());
    }

    @GetMapping("/{id}")
    public ResponseEntity<DoctorDto> findDoctorByDoctorId(@PathVariable Long id) {
        System.out.println("Doctor ID: " + id); // Debugging statement
        return  ResponseEntity.ok(doctorService.getDoctorId(id));
    }

    @PostMapping("/add")
    public ResponseEntity<DoctorDto> addDoctor(@RequestBody DoctorDto doctorDto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(doctorService.AddDoctor(doctorDto));
    }

    @GetMapping("/appointments")
    public ResponseEntity<List<AppointmentResponseDto>> getAllAppointments() {
        User user = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        return ResponseEntity.ok(appointmentService.getAllAppointmentOfDoctor(user.getId()));
    }
}
