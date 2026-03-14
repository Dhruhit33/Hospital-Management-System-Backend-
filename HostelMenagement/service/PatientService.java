package com.example.me.HostelMenagement.service;

import com.example.me.HostelMenagement.dto.PatinetDto;
import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface PatientService {


    List<PatinetDto> getAllPatinets(Integer pagenumber, Integer pagesize);

    PatinetDto getPatinetId(Long id);
    PatinetDto AddPatinet(PatinetDto patinetDto);

}

