package com.example.me.HostelMenagement.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OnbordDoctorRequestDto {
    private Long userId;
    private String specialty;
    private String name;
}
