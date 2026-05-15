package com.np.OnlineCourseMS.exceptions;

import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class ApiError {
    private int statusCode;
    private LocalDate errorCauseTime;
    private String message;
}
