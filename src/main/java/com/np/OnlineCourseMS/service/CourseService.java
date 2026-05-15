package com.np.OnlineCourseMS.service;

import com.np.OnlineCourseMS.Dto.CategoryResponse;
import com.np.OnlineCourseMS.Dto.CourseResponse;
import com.np.OnlineCourseMS.entities.Category;
import com.np.OnlineCourseMS.entities.Course;
import com.np.OnlineCourseMS.entities.Teacher;
import com.np.OnlineCourseMS.exceptions.CategoryNotFoundException;
import com.np.OnlineCourseMS.exceptions.CourseNotFoundEXception;
import com.np.OnlineCourseMS.exceptions.TeacherNotFoundException;
import com.np.OnlineCourseMS.repos.CategoryRepo;
import com.np.OnlineCourseMS.repos.CourseRepo;
import com.np.OnlineCourseMS.repos.TeacherRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CourseService {

    private final CategoryRepo catRepo;
    private final TeacherRepo teacherRepo;
    private final CourseRepo courseRepo;

    public CourseResponse editCourse(
            long id,
            String title,
            String description,
            BigDecimal fees,
            MultipartFile image
            ) throws IOException {
        Course course = courseRepo.findById(id).orElseThrow(() -> new CourseNotFoundEXception("courseId " + id +" not found."));
        course.setTitle(title);
        course.setDescription(description);
        course.setFees(fees);
        course.setImage(image.getBytes());

        return CourseResponse.fromEntity(courseRepo.save(course));
    }

    public List<CourseResponse> listAllCourses(){
     return courseRepo.findAll()
             .stream()
             .map(CourseResponse::fromEntity).toList();
    }


    public String createCourse(
            String title,
            String description,
            BigDecimal fees,
            MultipartFile image,
            String categoryName,
            String teacherName
            ) throws IOException {


        Category category = catRepo.findByCategoryName(categoryName)
                .orElseThrow(() -> new CategoryNotFoundException(categoryName+ " is not found."));

        Teacher teacher = teacherRepo.findByUsername(teacherName)
                .orElseThrow(() -> new TeacherNotFoundException(teacherName+ " is not found."));

        Course course = new Course();
        course.setTitle(title);
        course.setDescription(description);
        course.setFees(fees);
        if(image != null){
            course.setImage(image.getBytes());
        }
        category.addCourse(course);
        teacher.addCourse(course);
        courseRepo.save(course);
        return "coruse "+ title + " is create successfully." ;
    }

    public List<CategoryResponse> listAllCategory(){
        return catRepo.findAll().stream().map(CategoryResponse::fromEntity).toList();
    }

    public String createCourse(String catName){
       var cat = new Category();
       cat.setCategoryName(catName);
       catRepo.save(cat);
       return "category is created successfully.";
    }
}
