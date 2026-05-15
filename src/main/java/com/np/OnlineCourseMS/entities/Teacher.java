package com.np.OnlineCourseMS.entities;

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
@DiscriminatorValue("TEACHER")
public class Teacher extends  User{

    private BigDecimal newWorth;
    private String education;

    @ElementCollection
    private List<String> experties = new ArrayList<>();

    @OneToMany(mappedBy = "teacher")
    private List<Course> courses = new ArrayList<>();

    public void addCourse(Course course){
        courses.add(course);
        course.setTeacher(this);

    }

    public Teacher(String username, String password, String email, BigDecimal newWorth, String education) {
        super(username, password, email);
        this.newWorth = newWorth;
        this.education = education;
    }
}
