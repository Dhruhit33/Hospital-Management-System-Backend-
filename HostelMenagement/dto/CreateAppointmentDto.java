package com.example.me.HostelMenagement.dto;

import com.example.me.HostelMenagement.entity.Doctor;
import com.example.me.HostelMenagement.entity.Patinet;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CreateAppointmentDto {
    private Long id;
    private Long doctorId;
    private Long patientId;
    private LocalDateTime appointmentTime;
    private String reason;




}
