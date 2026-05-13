package com.np.OnlineCourseMS.entities;

import jakarta.persistence.Embeddable;

@Embeddable
public record CourseLesson(String title,String lessonLink) {
}
