package com.example.me.HostelMenagement.controller;

import com.example.me.HostelMenagement.dto.AppointmentResponseDto;
import com.example.me.HostelMenagement.dto.CreateAppointmentDto;
import com.example.me.HostelMenagement.dto.DoctorDto;
import com.example.me.HostelMenagement.dto.PatinetDto;
import com.example.me.HostelMenagement.entity.Patinet;
import com.example.me.HostelMenagement.repositry.DoctorRepository;
import com.example.me.HostelMenagement.repositry.PatinetRepositry;
import com.example.me.HostelMenagement.service.AppointmentService;
import com.example.me.HostelMenagement.service.DoctorService;
import com.example.me.HostelMenagement.service.PatientService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/public")
@RequiredArgsConstructor

public class PatinetController {
    private final PatientService patientService;
    private final AppointmentService appointmentService;



//    @GetMapping("/{id}")
//    public ResponseEntity<PatinetDto> getPatinetById(@PathVariable long id){
//        return  ResponseEntity.ok(patientService.getPatinetId(id));
//    }
//
//    @PostMapping("/add")
//    public ResponseEntity<PatinetDto> addPatinet(@RequestBody PatinetDto patinetDto) {
//        return ResponseEntity.ok(patientService.AddPatinet(patinetDto));
//    }

    @PostMapping("/appointments")
    public ResponseEntity<AppointmentResponseDto> createNewAppointment(
            @RequestBody CreateAppointmentDto createAppointmentDto) {


        return ResponseEntity.status(HttpStatus.CREATED).body(appointmentService.createNewAppointment(createAppointmentDto));
    }


}
