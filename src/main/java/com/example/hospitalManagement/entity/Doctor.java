package com.example.hospitalManagement.entity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Doctor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(length = 100)
    private String specialization;

    @Column(nullable = false, unique = true, length = 100)
    private String email;

//    Bidirectional mapping
    @ManyToMany(mappedBy = "doctors")        // Inverse side. To fetch all the departments from the doctor. ANd it does not create join column. Just the JPA uses it for ORM usage.
    private Set<Department> departments = new HashSet<>();


//    Birectional mapping
    @OneToMany(mappedBy = "doctor")
    private List<Appointment> appointmentList = new ArrayList<>();
}
