package com.example.me.HostelMenagement.service.Implement;

import com.example.me.HostelMenagement.dto.DoctorDto;
import com.example.me.HostelMenagement.dto.OnbordDoctorRequestDto;
import com.example.me.HostelMenagement.entity.Doctor;
import com.example.me.HostelMenagement.entity.User;
import com.example.me.HostelMenagement.entity.type.RoleType;
import com.example.me.HostelMenagement.repositry.DoctorRepository;
import com.example.me.HostelMenagement.repositry.UserRepository;
import com.example.me.HostelMenagement.service.DoctorService;
import lombok.RequiredArgsConstructor;
import org.hibernate.boot.model.naming.IllegalIdentifierException;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DoctorServiceImplement implements DoctorService {
    private final DoctorRepository doctorRepository;
    private final ModelMapper modelMapper;
    private final UserRepository userRepository;


    @Override
    public List<DoctorDto> getAllDoctors() {
        List<Doctor> doctors = doctorRepository.findAll();
        List<DoctorDto> doctorList = doctors
                .stream()
                .map(doctor -> modelMapper.map(doctor,DoctorDto.class))
                .toList();
        return doctorList;
    }

    @Override
    public DoctorDto getDoctorId(Long id) {
        Doctor doctor = doctorRepository.findById(id).orElseThrow();
        return modelMapper.map(doctor,DoctorDto.class);
    }

    @Override
    public DoctorDto AddDoctor(DoctorDto doctorDto) {
        Doctor doctor = modelMapper.map(doctorDto,Doctor.class);
        Doctor doctor1 = doctorRepository.save(doctor);
        return modelMapper.map(doctor1,DoctorDto.class);
    }

    @Override
    public DoctorDto onBoardNewDoctor(OnbordDoctorRequestDto doctorDto){
        User user = userRepository.findById(doctorDto.getUserId()).orElseThrow();

        if(doctorRepository.existsById(doctorDto.getUserId())){
            throw  new IllegalIdentifierException("Doctor already exists");
        }

        Doctor doctor = Doctor.builder()
                .name(doctorDto.getName())
                .spacification(doctorDto.getSpecialty())
                .user(user)
                .build();
        user.getRoles().add(RoleType.DOCTOR);

        return modelMapper.map(doctorRepository.save(doctor),DoctorDto.class);
    }




}
