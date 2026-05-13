package com.np.OnlineCourseMS.repos;

import com.np.OnlineCourseMS.entities.StudentCourse;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentCourseRepo extends JpaRepository<StudentCourse,Long> {
}
