package com.example.me.HostelMenagement.service;

import com.example.me.HostelMenagement.dto.DoctorDto;
import com.example.me.HostelMenagement.dto.OnbordDoctorRequestDto;
import com.example.me.HostelMenagement.entity.Doctor;
import org.jspecify.annotations.Nullable;

import java.util.List;

public interface DoctorService {
    List<DoctorDto> getAllDoctors();
    DoctorDto getDoctorId(Long id);
    DoctorDto AddDoctor(DoctorDto doctorDto);

    DoctorDto onBoardNewDoctor(OnbordDoctorRequestDto doctorDto);

}
