package com.cybersoft.jpa_zip1.entity;


import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@Entity(name = "courses")
public class CourseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Integer id;

    private String title;
    private Double duration;

    @JsonIgnore
    @OneToMany(mappedBy = "courses")
    private List<RegistrationEntity> registrations = new ArrayList<>();

}
