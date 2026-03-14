package com.example.me.HostelMenagement.dto;

import com.example.me.HostelMenagement.entity.type.BloodGroup;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BloodGroupCountResponceEntity {
    private BloodGroup bloodGroup;
    private Long count;

}
