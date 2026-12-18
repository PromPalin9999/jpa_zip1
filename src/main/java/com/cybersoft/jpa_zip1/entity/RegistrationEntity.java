package com.cybersoft.jpa_zip1.entity;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@Entity(name = "registration")
public class RegistrationEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Integer id;

    private LocalDate registrationDate;

    @ManyToOne
    @JoinColumn(name = "student_id")
    private StudentEntity students;

    @ManyToOne
    @JoinColumn(name = "course_id")
    private CourseEntity courses;

}
