package com.np.OnlineCourseMS.controller;

import com.np.OnlineCourseMS.Dto.CategoryRequest;
import com.np.OnlineCourseMS.Dto.CategoryResponse;
import com.np.OnlineCourseMS.Dto.CourseResponse;
import com.np.OnlineCourseMS.entities.Course;
import com.np.OnlineCourseMS.service.CourseService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/course-domain")
public class CourseDomainEntryController {

    private final CourseService courseService;

    @PutMapping("/course/edit/{id}")
    public ResponseEntity<CourseResponse> editCourse(
            @PathVariable Long id,
            @RequestParam("title") String title,
            @RequestParam("description") String description,
            @RequestParam("fees")BigDecimal fees,
            @RequestParam(value = "image",required = true)MultipartFile image ) throws IOException {

       var cResponse =  courseService.editCourse(id,title,description,fees,image);
       return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(cResponse);
    }

    @GetMapping("/list-all-courses")
    public List<CourseResponse> listAllCourses(){
       return  courseService.listAllCourses();
    }

    @PostMapping("/course/create")
    public ResponseEntity<String> createCourse(
            @RequestParam("title") String title,
            @RequestParam("description") String description,
            @RequestParam("fees")BigDecimal fees,
            @RequestParam(value = "image",required = true)MultipartFile image,
            @RequestParam("categoryName")String categoryName,
            @RequestParam("teacherName")String teacherName
            ) throws IOException {

        String returnString = courseService.createCourse(
                title,
                description,
                fees,
                image,
                categoryName,
                teacherName
        );

        return ResponseEntity.status(HttpStatus.CREATED).body(returnString);
    }



    @GetMapping("/category/list-all")
    public List<CategoryResponse> listAllCategory(){
        return courseService.listAllCategory();
    }

    @PostMapping("/category/create")
    public ResponseEntity<String> createCategory(@RequestBody CategoryRequest request){
        String returnString = courseService.createCourse(request.categoryName());
        return ResponseEntity.status(HttpStatus.CREATED).body(returnString);
    }

}
