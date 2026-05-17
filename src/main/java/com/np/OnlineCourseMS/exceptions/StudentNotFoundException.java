package com.np.OnlineCourseMS.exceptions;

public class StudentNotFoundException extends  RuntimeException{
    public StudentNotFoundException(String msg){
        super(msg);
    }
}
