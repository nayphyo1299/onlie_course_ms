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
public class Category {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(unique = true)
    private String categoryName;

    @OneToMany(mappedBy = "category")
    private List<Course> courses = new ArrayList<>();

    public void addCourse(Course c){
        courses.add(c);
        c.setCategory(this);
    }
}
