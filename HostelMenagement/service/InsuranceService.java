package com.example.me.HostelMenagement.service;

import com.example.me.HostelMenagement.entity.Insurance;
import com.example.me.HostelMenagement.entity.Patinet;
import com.example.me.HostelMenagement.repositry.InsuranceRepository;
import com.example.me.HostelMenagement.repositry.PatinetRepositry;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class InsuranceService {

    private final InsuranceRepository insuranceRepository;
    private final PatinetRepositry patinetRepositry;


    @Transactional
    public Patinet assignInsuranceToPatient(Insurance insurance, Long patientId) {
        Patinet patinet = patinetRepositry.findById(patientId).orElseThrow(() -> new EntityNotFoundException("Patinet not found"));
        patinet.setInsurance(insurance);
        insurance.setPatinet(patinet);//bydirectional consistancy maintanince

        return patinet;
    }
    @Transactional
    public Patinet dissaccociateInsurance(Long patientId) {
        Patinet patinet = patinetRepositry.findById(patientId).orElseThrow(() -> new EntityNotFoundException("Patinet not found"));
        patinet.setInsurance(null);
        return patinet;
    }
}
