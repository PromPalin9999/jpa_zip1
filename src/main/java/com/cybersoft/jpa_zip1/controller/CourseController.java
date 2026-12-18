package com.cybersoft.jpa_zip1.controller;


import com.cybersoft.jpa_zip1.response.BaseResponse;
import com.cybersoft.jpa_zip1.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/courses")
public class CourseController {

    @Autowired
    CourseService courseService;

    @GetMapping
    public ResponseEntity<BaseResponse> getCourses(@RequestParam(required = false) Double durationGreaterThan, Pageable pageable) {
        BaseResponse baseResponse = new BaseResponse();

        baseResponse.setData(courseService.getCourses(durationGreaterThan, pageable));
        return ResponseEntity.ok(baseResponse);
    }

    @GetMapping("/count")
    public ResponseEntity<BaseResponse> getCourseCount() {
        BaseResponse baseResponse = new BaseResponse();

        baseResponse.setData(courseService.getCourseCount());

        return ResponseEntity.ok(baseResponse);
    }

    @GetMapping("/{courseId}/students")
    public ResponseEntity<BaseResponse> getStudentByCourseId(@PathVariable Integer courseId) {
        BaseResponse baseResponse = new BaseResponse();

        baseResponse.setData(courseService.getStudentByCourseId(courseId));

        return ResponseEntity.ok(baseResponse);

    }

}
