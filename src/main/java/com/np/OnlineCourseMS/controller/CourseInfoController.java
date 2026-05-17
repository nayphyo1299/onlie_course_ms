package com.np.OnlineCourseMS.controller;

import com.np.OnlineCourseMS.Dto.CourseResponse;
import com.np.OnlineCourseMS.Dto.EnrolledCourseRequest;
import com.np.OnlineCourseMS.entities.CourseLesson;
import com.np.OnlineCourseMS.service.CourseService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/course-info")
public class CourseInfoController {

    private final CourseService courseService;

    @GetMapping("/get-enrolled-course/studentName")
    public List<CourseResponse> getEnrolledCourseByStudentName(@RequestParam String studentName){
      return  courseService.getEnrolledCourseByStudentName(studentName);
    }

    @PostMapping("/enrolled-course")
    public ResponseEntity<String> enrolledCorse(@RequestBody EnrolledCourseRequest request){
        String returnString = courseService.enrolledCourse(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(returnString);
    }

    @GetMapping("/get-courselessons/{id}")
    public List<CourseLesson> getAllCourseLessons(@PathVariable Long id){
        return  courseService.getCourseLessons(id);
    }

    @PostMapping("/add-courselessons/{id}")
    public ResponseEntity<String> addCourselessons(@RequestBody CourseLesson courseLesson, @PathVariable("id") Long courseId){
        String responseString =  courseService.addCourseLesson(courseLesson,courseId);
    return ResponseEntity.status(HttpStatus.CREATED).body(responseString);
    }
}
