package com.cybersoft.jpa_zip1.service;

import com.cybersoft.jpa_zip1.entity.CourseEntity;
import com.cybersoft.jpa_zip1.entity.StudentEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface CourseService {

    Page<CourseEntity> getCourses(Double durationGreaterThan, Pageable pageable);

    Long getCourseCount();

    List<StudentEntity> getStudentByCourseId(Integer courseId);
}
