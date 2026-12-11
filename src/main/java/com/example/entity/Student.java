package com.example.entity;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import javax.persistence.*;
import java.time.LocalDate;

@Data
@Getter
@Setter
@Entity
@Table(name = "students")
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, unique = true)
    private String studentNumber;

    private String gender;

    private LocalDate dateOfBirth;

    @Column(nullable = false)
    private String className;

    private String phone;

    private String email;

    private String address;

    @Column(length = 500)
    private String remarks;
}