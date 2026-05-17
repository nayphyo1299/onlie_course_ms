package com.np.OnlineCourseMS.Dto;

import com.np.OnlineCourseMS.entities.Course;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.math.BigDecimal;
import java.util.Base64;

@Getter
@Setter
@NoArgsConstructor
@ToString
public class CourseResponse {
    Long id;
    String title;
    String description;
    BigDecimal fees;
    int studentCount;
    String imageBase64;
    String categoryName;
    String teacherName;

    public CourseResponse(Long id, String title, String description, BigDecimal fees, int studentCount, byte[] imageBase64, String categoryName, String teacherName) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.fees = fees;
        this.studentCount = studentCount;
        this.imageBase64 =
                imageBase64 != null ? Base64.getEncoder().encodeToString(imageBase64) : null;
        this.categoryName = categoryName;
        this.teacherName = teacherName;
    }

    public CourseResponse(Long id, String title, String description, BigDecimal fees, int studentCount, String imageBase64, String categoryName, String teacherName) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.fees = fees;
        this.studentCount = studentCount;
        this.imageBase64 = imageBase64;
        this.categoryName = categoryName;
        this.teacherName = teacherName;
    }

    public static  CourseResponse fromEntity(Course course){
        return new CourseResponse(
                course.getId(),
                course.getTitle(),
                course.getDescription(),
                course.getFees(),
                course.getStudentCount(),
                course.getImage(),
                course.getCategory().getCategoryName(),
                course.getTeacher().getUsername()
        );
    }

}
