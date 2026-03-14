package com.example.me.HostelMenagement.entity;
import java.util.ArrayList;
import java.util.List;

import com.example.me.HostelMenagement.entity.type.BloodGroup;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.validator.internal.IgnoreForbiddenApisErrors;
import org.springframework.aot.generate.Generated;

import java.time.LocalDate;

@Entity
@ToString
@Getter
@Setter
@Table( // write quray
        name = "patinet",
        uniqueConstraints = {
                @UniqueConstraint(name = "unique_patient_email",columnNames = {"email"}),
                @UniqueConstraint(name = "unique_patient_name_birthdate " , columnNames = {"name","birth_date"})
        },
        indexes = {
                //for searching 0(logN)
                @Index(name = "Index_patient_birth_date",columnList = "birth_date")
        }
) // change table configration

@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Patinet {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;


//    @Column(name = "patient_name")
    private String name;

//    @ToString.Exclude
    @Column(name = "birth_date")
    private LocalDate birthDate;

    private String email;

    private String gender;


    @OneToOne
    @MapsId  //patient id == user id
    private User user;

    @Enumerated(EnumType.STRING)
    @Column(name = "blood_group")
    private BloodGroup bloodGroup;

//Marge update and sve metea secon one
    @OneToOne(cascade = {CascadeType.ALL},orphanRemoval = true)//perent is delete than insurance delete
    @JoinColumn(name = "patient_insurance_id") // owning side
    private Insurance insurance;

//fetch = FetchType.LAZY
    @OneToMany(mappedBy = "patinet",cascade = {CascadeType.REMOVE},orphanRemoval = true)
    @ToString.Exclude
    private List<Appointment> appointments = new ArrayList<>();


}
