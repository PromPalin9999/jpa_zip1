package com.cybersoft.jpa_zip1.service.imp;


import com.cybersoft.jpa_zip1.entity.CourseEntity;
import com.cybersoft.jpa_zip1.entity.RegistrationEntity;
import com.cybersoft.jpa_zip1.entity.StudentEntity;
import com.cybersoft.jpa_zip1.repository.CourseRepository;
import com.cybersoft.jpa_zip1.repository.RegistrationRepository;
import com.cybersoft.jpa_zip1.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class CourseServiceImp implements CourseService {

    @Autowired
    private CourseRepository courseRepository;

    @Autowired
    private RegistrationRepository registrationRepository;

    @Override
    public Page<CourseEntity> getCourses(Double durationGreaterThan, Pageable pageable) {
        if (durationGreaterThan != null) {
            return courseRepository.findCoursesLongerThan(durationGreaterThan, pageable);
        }
        return courseRepository.findAll(pageable);
    }

    @Override
    public Long getCourseCount() {
        return courseRepository.count();
    }

    @Override
    public List<StudentEntity> getStudentByCourseId(Integer courseId) {
        courseRepository.findById(courseId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Course not Found: CourseId " + courseId));
        return registrationRepository
                .findByCoursesId(courseId)
                .stream()
                .map(RegistrationEntity::getStudents)
                .toList();
    }
}
