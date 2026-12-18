package com.cybersoft.jpa_zip1.service;

import com.cybersoft.jpa_zip1.entity.CourseEntity;
import com.cybersoft.jpa_zip1.entity.StudentEntity;
import com.cybersoft.jpa_zip1.request.InsertStudentRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface StudentService {

    void insertStudent(InsertStudentRequest insertStudentRequest);

    List<StudentEntity> getStudent();

    StudentEntity getStudentById(Integer id);

    void updateStudent(Integer id, InsertStudentRequest insertStudentRequest);

    void delStudent(Integer id);

    List<StudentEntity> getStudentByName(String name);

    void insertStudentCourses(Integer studentId, List<Integer> courseIds);

    List<CourseEntity> getCourseByStudentId(Integer studentId);

    void insertStudentCourse(Integer studentId, Integer courseId);

    void delStudentCourse(Integer studentId, Integer courseId);

    Page<StudentEntity> searchStudent(String name, Integer from, Integer to, String emailDomain, Pageable pageable);
}
