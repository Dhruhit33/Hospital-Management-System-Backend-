package com.example.me.HostelMenagement.controller;

import com.example.me.HostelMenagement.dto.DoctorDto;
import com.example.me.HostelMenagement.dto.OnbordDoctorRequestDto;
import com.example.me.HostelMenagement.dto.PatinetDto;
import com.example.me.HostelMenagement.entity.Doctor;
import com.example.me.HostelMenagement.service.DoctorService;
import com.example.me.HostelMenagement.service.PatientService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin")
@RequiredArgsConstructor

public class AdminController {
    private final PatientService patientService;
    private final DoctorService doctorService;

    @GetMapping("/patinets")
    public ResponseEntity<List<PatinetDto>> getAllPatinets(
            @RequestParam(value = "page",defaultValue = "0")Integer pageNumber,
            @RequestParam(value = "size",defaultValue = "10")Integer pageSize
    ){
        return ResponseEntity.ok(patientService.getAllPatinets(pageNumber,pageSize));
    }

    @PostMapping("/onBoardNewDoctor")
    public ResponseEntity<DoctorDto> onBoardNewDoctor(@RequestBody OnbordDoctorRequestDto doctorDto){
        return ResponseEntity.status(HttpStatus.CREATED).body(doctorService.onBoardNewDoctor(doctorDto));
    }

}
