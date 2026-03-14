package com.example.me.HostelMenagement.service.Implement;

import com.example.me.HostelMenagement.dto.PatinetDto;
import com.example.me.HostelMenagement.entity.Patinet;
import com.example.me.HostelMenagement.repositry.PatinetRepositry;
import com.example.me.HostelMenagement.service.PatientService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PatinetServiceImplement implements PatientService {

    private final PatinetRepositry patinetRepositry;
    private final ModelMapper modelMapper;



    @Override
    public List<PatinetDto> getAllPatinets(Integer pagenumber, Integer pagesize) {
        return patinetRepositry.findAll(PageRequest.of(pagenumber,pagesize))
                .stream()
                .map(patinet -> modelMapper.map(patinet,PatinetDto.class))
                .collect(Collectors.toList());
    }

    @Override
    public PatinetDto getPatinetId(Long id) {
        Patinet patinet = patinetRepositry.findById(id).orElseThrow();
        return modelMapper.map(patinet, PatinetDto.class);
    }

    @Override
    public PatinetDto AddPatinet(PatinetDto patinetDto) {
        Patinet patinet = modelMapper.map(patinetDto,Patinet.class);
        Patinet patinet1 = patinetRepositry.save(patinet);
        return modelMapper.map(patinet1,PatinetDto.class);
    }
}
