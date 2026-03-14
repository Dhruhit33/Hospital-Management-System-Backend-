package com.example.me.HostelMenagement.repositry;

import com.example.me.HostelMenagement.entity.type.BloodGroup;
import jakarta.transaction.Transactional;
import org.hibernate.query.Page;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import com.example.me.HostelMenagement.entity.Patinet;

import java.awt.print.Pageable;
import java.time.LocalDate;
import java.util.List;

@Repository
public interface PatinetRepositry extends JpaRepository<Patinet, Long> {

//    Patinet findByName(String name);
//
//    List<Patinet> findByBirthDateOrEmail(LocalDate of, String mail);

//    @Query("SELECT p FROM Patinet p WHERE p.bloodGroup = ?1")
//    List<Patinet> findByBloodGroup(@Param("bloodGroup") BloodGroup bloodGroup);

//    @Query("select p from Patinet p where p.birthDate > :birthDate")
//    List<Patinet> findByBornAfterDate(@Param("birthDate") LocalDate birthDate);

//    @Query("SELECT p.bloodGroup,Count(p) from Patinet p group by p.bloodGroup")
//    List<Object[]> countEachBloodGroupType();
 //    @Transactional
//    @Modifying
//    @Query("UPDATE Patinet p SET p.name = :name WHERE p.id = :id")
//    int updateNameWithId(@Param("name")  String name, @Param("id") Long id);


    //@Quary("SQL quary",nativeQuary = true) so also run not come error


    //paggible object
//    @Query(value = "select * from patinet", nativeQuery = true)
//    Page<Patinet> findAllPatinets(Pageable pageable);

    //List,gethering more information than used
}
