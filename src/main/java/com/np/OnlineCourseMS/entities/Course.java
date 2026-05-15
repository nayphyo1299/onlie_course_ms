package com.np.OnlineCourseMS.entities;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(unique = true)
    private String title;
    @Column(columnDefinition = "text")
    private String description;
    private BigDecimal fees;
    private int studentCount;

    @Lob
    private byte[] image;

    @ManyToOne
    @JoinColumn(name = "category_id")
    @JsonBackReference
    private Category category;

    @ElementCollection(fetch = FetchType.EAGER)
    private List<CourseLesson> courseLessons = new ArrayList<>();

    public void addCourseLesson(CourseLesson courseLesson){
        courseLessons.add(courseLesson);

    }

    @ManyToOne(cascade = CascadeType.ALL,fetch = FetchType.EAGER)
    @JsonBackReference
    private Teacher teacher;

    @OneToMany(mappedBy = "course")
    private List<StudentCourse> studentCourses = new ArrayList<>();

    private void addStudentCourse(StudentCourse stCourse){
        studentCourses.add(stCourse);
        stCourse.setCourse(this);
    }

}
