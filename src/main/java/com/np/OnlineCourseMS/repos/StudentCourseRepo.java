package com.np.OnlineCourseMS.repos;

import com.np.OnlineCourseMS.Dto.CourseResponse;
import com.np.OnlineCourseMS.entities.StudentCourse;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StudentCourseRepo extends JpaRepository<StudentCourse,Long> {

    @Query("""
    select new com.np.OnlineCourseMS.Dto.CourseResponse(
    cou.id,
    cou.title,
    cou.description,
    cou.fees,
    cou.studentCount,
    cou.image,
    cat.categoryName,
    t.username
  )
     from Category cat join cat.courses cou
     join cou.teacher t 
     join cou.studentCourses stcou
     join stcou.student st 
     where st.username = ?1
""")
    List<CourseResponse> getEnrolledCourseByStudentName(String name);
}
