package com.cybersoft.jpa_zip1.service.imp;


import com.cybersoft.jpa_zip1.entity.CourseEntity;
import com.cybersoft.jpa_zip1.entity.RegistrationEntity;
import com.cybersoft.jpa_zip1.entity.StudentEntity;
import com.cybersoft.jpa_zip1.repository.CourseRepository;
import com.cybersoft.jpa_zip1.repository.RegistrationRepository;
import com.cybersoft.jpa_zip1.repository.StudentRepository;
import com.cybersoft.jpa_zip1.request.InsertStudentRequest;
import com.cybersoft.jpa_zip1.service.StudentService;
import jakarta.persistence.criteria.Predicate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class StudentServiceImp implements StudentService {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private CourseRepository courseRepository;

    @Autowired
    private RegistrationRepository registrationRepository;

    @Override
    public void insertStudent(InsertStudentRequest request) {
        StudentEntity student = new StudentEntity();
        student.setName(request.getName());
        student.setEmail(request.getEmail());
        student.setAge(request.getAge());

        studentRepository.save(student);
    }

    @Override
    public List<StudentEntity> getStudent() {
        return studentRepository.findAll();
    }

    @Override
    public StudentEntity getStudentById(Integer id) {
        return studentRepository
                .findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Student not found"));
    }

    @Override
    public void updateStudent(Integer id, InsertStudentRequest request) {
        StudentEntity updStudent = getStudentById(id);
        updStudent.setName(request.getName());
        updStudent.setEmail(request.getEmail());
        updStudent.setAge(request.getAge());

        studentRepository.save(updStudent);
    }

    @Override
    public void delStudent(Integer id) {
        StudentEntity delStu = getStudentById(id);
        studentRepository.delete(delStu);
    }

    @Override
    public List<StudentEntity> getStudentByName(String name) {
        return studentRepository.searchByName(name);
    }

    @Override
    @Transactional
    public void insertStudentCourses(Integer studentId, List<Integer> courseIds) {
        StudentEntity student = getStudentById(studentId);

        for (Integer courseId : courseIds) {
            register(student, getCourseById(courseId));
        }
    }

    @Override
    public List<CourseEntity> getCourseByStudentId(Integer studentId) {
        getStudentById(studentId);
        return registrationRepository
                .findByStudentsId(studentId)
                .stream()
                .map(RegistrationEntity::getCourses)
                .toList();
    }

    @Override
    public void insertStudentCourse(Integer studentId, Integer courseId) {
        register(getStudentById(studentId), getCourseById(courseId));

    }

    @Override
    public void delStudentCourse(Integer studentId, Integer courseId) {

        RegistrationEntity delReg = registrationRepository
                .findByStudentsIdAndCoursesId(studentId, courseId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Registration not found: StudentId " + studentId + ", CourseId " + courseId));


        registrationRepository.delete(delReg);
    }

    @Override
    public Page<StudentEntity> searchStudent(String name, Integer from, Integer to,
                                             String emailDomain, Pageable pageable) {
        if (from != null && to != null && from > to) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "ageFrom must be <= ageTo");
        }

        Specification<StudentEntity> spec = (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();

//          name
            if (name != null && !name.isBlank()) {
                predicates.add(cb.like(cb.lower(root.get("name")), "%" + name.toLowerCase() + "%"));
            }

//          age
//            from
            if (from != null) {
                predicates.add(cb.greaterThanOrEqualTo(root.get("age"), from));
            }
//            to
            if (to != null) {
                predicates.add(cb.lessThanOrEqualTo(root.get("age"), to));
            }

//          email domain
            if (emailDomain != null && !emailDomain.isBlank()) {
                predicates.add(cb.like(root.get("email"), "%" + emailDomain));
            }


            return cb.and(predicates.toArray(new Predicate[0]));
        };
        return studentRepository.findAll(spec, pageable);
    }


    // ===== Helper methods =====

    private CourseEntity getCourseById(Integer courseId) {
        return courseRepository
                .findById(courseId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Course not found: CourseId " + courseId));

    }

    private void register(StudentEntity student, CourseEntity course) {
        RegistrationEntity registration = new RegistrationEntity();

        if (registrationRepository.existsByStudentsIdAndCoursesId(student.getId(), course.getId())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Student already registered: StudentId " + student.getId() + ", CourseId " + course.getId());
        }

        registration.setStudents(student);
        registration.setCourses(course);
        registration.setRegistrationDate(LocalDate.now());

        registrationRepository.save(registration);
    }


}

























