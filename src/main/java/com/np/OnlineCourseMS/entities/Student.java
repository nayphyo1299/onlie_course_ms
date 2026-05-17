package com.np.OnlineCourseMS.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
@DiscriminatorValue("STUDENT")
public class Student extends User{

    private String address;
    @Enumerated(EnumType.STRING)
    private Education education;

    @OneToMany(mappedBy = "student")
    private List<StudentCourse> studentCourses = new ArrayList<>();

    public void addStudentCourse(StudentCourse sc){
        studentCourses.add(sc);
        sc.setStudent(this);
    }

    public Student(String username,String password,String email,String address,Education education){
        super(username,password,email);
        this.address=address;
        this.education=education;
    }
}
