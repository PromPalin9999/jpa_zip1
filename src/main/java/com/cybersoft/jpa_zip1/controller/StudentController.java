package com.cybersoft.jpa_zip1.controller;


import com.cybersoft.jpa_zip1.entity.CourseEntity;
import com.cybersoft.jpa_zip1.request.InsertStudentRequest;
import com.cybersoft.jpa_zip1.response.BaseResponse;
import com.cybersoft.jpa_zip1.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    @Autowired
    private StudentService studentService;

    @PostMapping
    public ResponseEntity<BaseResponse> insertStudent(@Valid @RequestBody InsertStudentRequest request) {
        BaseResponse baseResponse = new BaseResponse();

        studentService.insertStudent(request);
        baseResponse.setMessage("Student addded successfully");
        return ResponseEntity.ok(baseResponse);
    }

    @GetMapping
    public ResponseEntity<BaseResponse> getStudent() {
        BaseResponse baseResponse = new BaseResponse();

        baseResponse.setData(studentService.getStudent());

        return ResponseEntity.ok(baseResponse);
    }

    @GetMapping("/{id}")
    public ResponseEntity<BaseResponse> getStudentById(@PathVariable Integer id) {
        BaseResponse baseResponse = new BaseResponse();

        baseResponse.setData(studentService.getStudentById(id));

        return ResponseEntity.ok(baseResponse);
    }

    @PutMapping("/{id}")
    public ResponseEntity<BaseResponse> updateStudent(@PathVariable Integer id, @Valid @RequestBody InsertStudentRequest request) {

        BaseResponse baseResponse = new BaseResponse();

        studentService.updateStudent(id, request);

        baseResponse.setMessage("Student updated successfully");

        return ResponseEntity.ok(baseResponse);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<BaseResponse> delStudent(@PathVariable Integer id) {
        BaseResponse baseResponse = new BaseResponse();

        studentService.delStudent(id);

        baseResponse.setMessage("Student deleted successfully");

        return ResponseEntity.ok(baseResponse);
    }

    @GetMapping("/search")
    public ResponseEntity<BaseResponse> getStudentByName(@RequestParam String name) {
        BaseResponse baseResponse = new BaseResponse();

        baseResponse.setData(studentService.getStudentByName(name));

        return ResponseEntity.ok(baseResponse);
    }

    @PostMapping("/{studentId}/courses")
    public ResponseEntity<BaseResponse> insertStudentCourses(@PathVariable Integer studentId, @RequestBody List<Integer> courseIds) {
        BaseResponse baseResponse = new BaseResponse();
        studentService.insertStudentCourses(studentId, courseIds);
        baseResponse.setMessage("Courses registered successfully");

        return ResponseEntity.ok(baseResponse);
    }


    @GetMapping("/{studentId}/courses")
    public ResponseEntity<BaseResponse> getCourseByStudentId(@PathVariable Integer studentId) {
        BaseResponse baseResponse = new BaseResponse();

        baseResponse.setData(studentService.getCourseByStudentId(studentId));

        return ResponseEntity.ok(baseResponse);
    }

    @PostMapping("/{studentId}/courses/{courseId}")
    public ResponseEntity<BaseResponse> insertStudentCourse(@PathVariable Integer studentId, @PathVariable Integer courseId) {
        BaseResponse baseResponse = new BaseResponse();

        studentService.insertStudentCourse(studentId, courseId);
        baseResponse.setMessage("Course registered successfully");

        return ResponseEntity.ok(baseResponse);
    }

    @DeleteMapping("/{studentId}/courses/{courseId}")
    public ResponseEntity<BaseResponse> delStudentCourse(@PathVariable Integer studentId, @PathVariable Integer courseId) {
        BaseResponse baseResponse = new BaseResponse();

        studentService.delStudentCourse(studentId, courseId);

        baseResponse.setMessage("Course deleted successfully");

        return ResponseEntity.ok(baseResponse);
    }

    @GetMapping("/searchs")
    public ResponseEntity<BaseResponse> searchStudent(@RequestParam(required = false) String name,
                                                      @RequestParam(required = false) Integer from,
                                                      @RequestParam(required = false) Integer to,
                                                      @RequestParam(required = false) String emailDomain,
                                                      Pageable pageable) {
        BaseResponse baseResponse = new BaseResponse();

        baseResponse.setData(studentService.searchStudent(name, from, to, emailDomain, pageable));

        return ResponseEntity.ok(baseResponse);
    }


}





































