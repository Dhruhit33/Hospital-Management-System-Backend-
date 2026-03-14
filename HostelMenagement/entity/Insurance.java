package com.example.me.HostelMenagement.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Insurance {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false,unique = true,length = 50)
    private String PolicyNumber;

    @Column(nullable = false,length = 100)
    private String Provider;

    @Column(nullable = false)
    private String ValidUntile;

    @CreationTimestamp //directly include date
    @Column(nullable = false,updatable = false)
    private LocalDateTime createddAt;

    @OneToOne(mappedBy = "insurance") // by directional  and inverse side
    private Patinet patinet;
}
