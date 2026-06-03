package com.example.hospitalManagement.repository;
import com.example.hospitalManagement.dto.BloodGroupCountResponseEntity;
import com.example.hospitalManagement.entity.Patient;
import com.example.hospitalManagement.entity.type.BloodGroupType;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;


@Repository
public interface PatientRepository extends JpaRepository<Patient, Long> {
//    Query Methods

//    Patient findByName(String diyaPatel);

//    Patient findByBirthDateOrEmail(LocalDate birthDate, String email);
//    List<Patient> findByBirthDateOrEmail(LocalDate birthDate, String email);

//    List<Patient> findByBirthDateBetween(LocalDate startDate, LocalDate endDate);

//    List<Patient> findByNameContaining(String query);

//    List<Patient> findByNameContainingOrderByIdDesc(String query);

//    JPQL Queries varient of SQL ---------------------------------------------
//    @Query("select p from Patient p where p.bloodGroup = ?1")
//    List<Patient> findByBloodGroup(@Param("bloodGroup") BloodGroupType bloodGroup);

//    @Query("select p from  Patient p where p.birthDate > :birthDate")
//    List<Patient> findByBornAfterDate(@Param("birthDate") LocalDate birthDate);

//    @Query("select p.bloodGroup, count(p) from Patient p group by p.bloodGroup")
//    List<Object[]> countEachBloodGroupType();

//    Native Queries -------------------------------------------------------------
//    @Query(value = "select * from patient", nativeQuery = true)
//    List<Patient> findAllPatients();

//    Modifying Data needs Transactional and Modifying Annotations ----------------
//    @Transactional
//    @Modifying
//    @Query("update Patient p set p.name = :name where p.id = :Id")
//    int updateNameWithId(@Param("name") String name, @Param("Id") Long Id);

//    Using DTO projection ------------------------------------------------------
//    @Query("select new com.example.hospitalManagement.dto.BloodGroupCountResponseEntity(p.bloodGroup, count(p)) from Patient p group by p.bloodGroup")
//    List<BloodGroupCountResponseEntity> countEachBloodGroupType();

//    Pagination  -------------------------------------------------------------------
    @Query(value = "select * from patient", nativeQuery = true)
    Page<Patient> findAllPatients(Pageable pageable);

}

