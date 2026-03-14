package com.example.me.HostelMenagement.repositry;

import com.example.me.HostelMenagement.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartmentRepository extends JpaRepository<Department, Long> {
}