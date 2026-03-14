package com.example.me.HostelMenagement.repositry;

import com.example.me.HostelMenagement.entity.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
}