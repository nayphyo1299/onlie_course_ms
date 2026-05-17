package com.np.OnlineCourseMS.service;

import com.np.OnlineCourseMS.Dto.CategoryResponse;
import com.np.OnlineCourseMS.Dto.CourseResponse;
import com.np.OnlineCourseMS.Dto.EnrolledCourseRequest;
import com.np.OnlineCourseMS.entities.*;
import com.np.OnlineCourseMS.exceptions.*;
import com.np.OnlineCourseMS.repos.*;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import static org.springframework.data.jpa.domain.AbstractPersistable_.id;

@Service
@RequiredArgsConstructor
public class CourseService {

    private final CategoryRepo catRepo;
    private final TeacherRepo teacherRepo;
    private final CourseRepo courseRepo;
    private final StudentRepo studentRepo;
    private final StudentCourseRepo studentCourseRepo;
    private final SiteOwnerRepo siteOwnerRepo;

    public List<CourseResponse> getEnrolledCourseByStudentName(String studentName){
        return studentCourseRepo.getEnrolledCourseByStudentName(studentName);
    }



//    public Student findStudentByName(String name){
//        return studentRepo.findByUsername(name)
//                .orElseThrow(() ->new StudentNotFoundException("student "+ name " is not found."));
//    }

    @Transactional
    public String enrolledCourse(EnrolledCourseRequest request){
        Student student = studentRepo.findByUsername(request.studentName())
                .orElseThrow(() -> new StudentNotFoundException("student "+ request.studentName()+ " is not found."));

        for(long id: request.courseIdArray()){
            Course course = courseRepo.findById(id)
                    .orElseThrow(() -> new CourseNotFoundEXception("Course "+ id + " not found."));
            StudentCourse studentCourse = new StudentCourse();
            studentCourse.setEnrollDate(LocalDate.now());
            studentCourse.setComplement(0);
            course.addStudentCourse(studentCourse);
            student.addStudentCourse(studentCourse);
            course.setStudentCount(course.getStudentCount()+1);
            studentCourseRepo.save(studentCourse);

            double eightyPercent = course.getFees().doubleValue() * 0.8;
            Teacher teacher = course.getTeacher();
            teacher.setNewWorth(teacher.getNewWorth().add(BigDecimal.valueOf(eightyPercent)));

            double tewntyPercent = course.getFees().doubleValue() * 0.2;
            SiteOwner siteOwner = siteOwnerRepo.findByUsername("james").orElseThrow(() ->new SiteOwnerNotFound("james not found."));
            siteOwner.setPaltformShare(siteOwner.getPaltformShare().add(BigDecimal.valueOf(tewntyPercent)));


        }

        return "student succesfully enrolled.";
    }

    public List<CourseLesson> getCourseLessons(Long id){
        Course course = courseRepo.findById(id)
                .orElseThrow(() -> new CourseNotFoundEXception("Course "+ id + " not found."));
       return  course.getCourseLessons();

    }

    public String addCourseLesson(CourseLesson courseLesson,long id){
        Course course = courseRepo.findById(id)
                .orElseThrow(() -> new CourseNotFoundEXception("Course "+ id + " not found."));
        course.addCourseLesson(new CourseLesson(courseLesson.title(),courseLesson.lessonLink()));
        courseRepo.save(course);
        return "Successfullly add course lessons.";

    }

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
