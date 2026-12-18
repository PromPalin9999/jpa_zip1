package com.cybersoft.jpa_zip1.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@Entity(name = "students")
public class StudentEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Integer id;

    private String name;
    private String email;
    private Integer age;

    @JsonIgnore
    @OneToMany(mappedBy = "students")
    private List<RegistrationEntity> registrations = new ArrayList<>();

}
