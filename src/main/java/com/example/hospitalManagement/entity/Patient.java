package com.example.hospitalManagement.entity;
import com.example.hospitalManagement.entity.type.BloodGroupType;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.hibernate.annotations.CreationTimestamp;
import org.springframework.data.annotation.CreatedDate;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;


@Entity
@ToString
@Getter
@Setter
@Table(
        name = "patient",
        uniqueConstraints = {
                @UniqueConstraint(name = "unique_patient_email", columnNames = {"email"}),
                @UniqueConstraint(name = "unique_patient_name_birthdata", columnNames = {"name", "birthDate"})
        },
        indexes = {
                @Index(name = "idx_patient_birth_date", columnList = "birthDate")
        }
)
public class Patient {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 40)
    private String name;

//    Excluded birthDate to test the Query Methods in repo
//    @ToString.Exclude
    private LocalDate birthDate;

    @Column(unique = true, nullable = false)
    private String email;
    private String gender;

    @CreationTimestamp
    @Column(updatable = false)
    private LocalDateTime createdAt;

//    private String bloodGroup;
    @Enumerated(EnumType.STRING)
    private BloodGroupType bloodGroup;


//    Cascade means if we save an instance of patient and it has unsaved instance of Insurance,
//    it saves the insurance instance and saves the patient.
//    @OneToOne(cascade = {CascadeType.MERGE, CascadeType.PERSIST})

//    When any Patient wants disassociate with Insurance, we set the insurance to null and removes insurance
    @OneToOne(cascade = {CascadeType.ALL}, orphanRemoval = true)
    @JoinColumn(name = "patient_insurance_id")   // Owning side
    private Insurance insurance;


//    Inverse side
//    If Patient is deleted all the appointments related to Patient are deleted.
//    if we do patient.appointmentList().remove(appointement), then the appointment without Patient will be removed by orphanRemoval = true.
    @OneToMany(mappedBy = "patient", cascade = {CascadeType.REMOVE}, orphanRemoval = true)   // we have to use mappedby so that no column will be created again in Patient. It is just used by JPA for ORM usage.
    @ToString.Exclude
    private List<Appointment> appointmentList = new ArrayList<>();


//    @Override
//    public String toString() {
//        return "Patient{" +
//                "id=" + id +
//                ", name='" + name + '\'' +
//                ", birthDate=" + birthDate +
//                ", email='" + email + '\'' +
//                ", gender='" + gender + '\'' +
//                '}';
//    }
}

























//package com.example.hospitalManagement.entity;
//import jakarta.persistence.*;
//import lombok.Getter;
//import lombok.Setter;
//import lombok.ToString;
//import org.hibernate.annotations.CreationTimestamp;
//import org.springframework.data.annotation.CreatedDate;
//
//import java.time.LocalDate;
//import java.time.LocalDateTime;
//
//
//@Entity
//@ToString
//@Getter
//@Setter
//@Table(
//        name = "patient_tbl",
//        uniqueConstraints = {
//                @UniqueConstraint(name = "unique_patient_email", columnNames = {"email"}),
//                @UniqueConstraint(name = "unique_patient_name_birthdata", columnNames = {"name", "birthDate"})
//        },
//        indexes = {
//                @Index(name = "idx_patient_birth_date", columnList = "birthDate")
//        }
//)
//public class Patient {
//
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long id;
//
//    @Column(name = "patient_name", nullable = false, length = 40)
//    private String name;
//
//    @ToString.Exclude
//    private LocalDate birthDate;
//
//    @Column(unique = true, nullable = false)
//    private String email;
//    private String gender;
//
//    @CreationTimestamp
//    @Column(updatable = false)
//    private LocalDateTime createdAt;
//
////    @Override
////    public String toString() {
////        return "Patient{" +
////                "id=" + id +
////                ", name='" + name + '\'' +
////                ", birthDate=" + birthDate +
////                ", email='" + email + '\'' +
////                ", gender='" + gender + '\'' +
////                '}';
////    }
//}
