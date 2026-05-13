package com.np.OnlineCourseMS.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class StudentCourse {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private int complement;
    private LocalDate enrollDate;

    @ManyToOne
    private Student student;
    @ManyToOne
    private Course course;
}
