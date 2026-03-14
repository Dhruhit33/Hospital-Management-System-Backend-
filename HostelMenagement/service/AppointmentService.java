package com.example.me.HostelMenagement.service;

import com.example.me.HostelMenagement.dto.AppointmentResponseDto;
import com.example.me.HostelMenagement.dto.CreateAppointmentDto;
import com.example.me.HostelMenagement.entity.Appointment;
import com.example.me.HostelMenagement.entity.Doctor;
import com.example.me.HostelMenagement.entity.Patinet;
import com.example.me.HostelMenagement.repositry.AppointmentRepository;
import com.example.me.HostelMenagement.repositry.DoctorRepository;
import com.example.me.HostelMenagement.repositry.PatinetRepositry;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.security.access.annotation.Secured;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;

import javax.print.Doc;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AppointmentService {
    private final AppointmentRepository appointmentRepository;
    private final DoctorRepository doctorRepository;
    private final PatinetRepositry patinetRepositry;
    private final ModelMapper modelMapper;

    @Transactional
    @Secured("ROLE_PATIENT")//only call patient
    public Appointment createNewAppointment(Appointment appointment,long doctorId,long patinetId){
        Doctor doctor = doctorRepository.findById(doctorId).orElseThrow();
        Patinet patinet = patinetRepositry.findById(patinetId).orElseThrow();

        if(appointment.getId() != null)throw new IllegalArgumentException("Appointment should not have an id");
        appointment.setDoctor(doctor);
        appointment.setPatinet(patinet);

        patinet.getAppointments().add(appointment);// to maintain bydirectional consistancy
        return appointmentRepository.save(appointment);

    }


    @Transactional
    @PreAuthorize("hasAuthority('appointment : write') or  #doctorId == authentication.principal.id")
    public Appointment reAssignAppointment(Long appointmentId,Long doctorId){
        Appointment appointment = appointmentRepository.findById(appointmentId).orElseThrow();
        Doctor doctor = doctorRepository.findById(doctorId).orElseThrow();

        appointment.setDoctor(doctor);
        return appointment;
    }

    @PreAuthorize("hasRole('ADMIN') AND (hasRole('DOCTOR') || #doctorId == authentication.principal.id)")
    public List<AppointmentResponseDto> getAllAppointmentOfDoctor(Long doctorId){
        Doctor doctor = doctorRepository.findById(doctorId).orElseThrow();

        return doctor.getAppointments()
                .stream()
                .map(appointment -> modelMapper.map(appointment, AppointmentResponseDto.class))
                .toList();

    }


    public AppointmentResponseDto createNewAppointment(CreateAppointmentDto createAppointmentDto) {
        if(createAppointmentDto.getDoctorId() == null || createAppointmentDto.getPatientId() == null){
            throw new IllegalArgumentException("DoctorId and Patinet not in system");
        }
        Doctor doctor = doctorRepository.findById(createAppointmentDto.getDoctorId()).orElseThrow();
        Patinet patinet = patinetRepositry.findById(createAppointmentDto.getPatientId()).orElseThrow();


        Appointment appointment = modelMapper.map(createAppointmentDto, Appointment.class);
        patinet.getAppointments().add(appointment);

        doctor.getAppointments().add(appointment);

        return modelMapper.map(appointmentRepository.save(appointment), AppointmentResponseDto.class);

    }
}
