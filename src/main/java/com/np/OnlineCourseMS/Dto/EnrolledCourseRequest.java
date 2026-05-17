package com.np.OnlineCourseMS.Dto;

import java.util.List;

public record EnrolledCourseRequest(
        List<Long> courseIdArray,
        String studentName
) {
}
