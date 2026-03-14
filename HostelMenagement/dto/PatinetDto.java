package com.example.me.HostelMenagement.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class PatinetDto {
    private Long id;
    private String name;
    private LocalDate birthDate;
    private String email;
    private String gender;
}
