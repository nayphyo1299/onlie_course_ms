package com.np.OnlineCourseMS.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(SiteOwnerNotFound.class)
    public ResponseEntity<String> siteOwnerNotFound(SiteOwnerNotFound sonf){
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(sonf.getMessage());
    }

    @ExceptionHandler(StudentNotFoundException.class)
    public ResponseEntity<String > studentNotFound(StudentNotFoundException snf){
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(snf.getMessage());
    }

    @ExceptionHandler(UserNameNotFoundException.class)
    public ResponseEntity<String> userNameNotFound(UserNameNotFoundException unf){
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(unf.getMessage());
    }

    @ExceptionHandler(CategoryNotFoundException.class)
    public ResponseEntity<String> categoryNotFound(CategoryNotFoundException cnf){
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(cnf.getMessage());
    }

    @ExceptionHandler(TeacherNotFoundException.class)
    public ResponseEntity<String> teacherNotFound(TeacherNotFoundException tnf){
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(tnf.getMessage());
    }

    @ExceptionHandler(CourseNotFoundEXception.class)
    public ResponseEntity<String> courseNotFound(CourseNotFoundEXception conf){
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(conf.getMessage());
    }
}
