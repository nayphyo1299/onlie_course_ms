package com.np.OnlineCourseMS.controller;

import com.np.OnlineCourseMS.Dto.LoginRequest;
import com.np.OnlineCourseMS.Dto.RegisterRequest;
import com.np.OnlineCourseMS.entities.Teacher;
import com.np.OnlineCourseMS.exceptions.TeacherNotFoundException;
import com.np.OnlineCourseMS.repos.TeacherRepo;
import com.np.OnlineCourseMS.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private AuthService authService;
    @Autowired
    private TeacherRepo teacherRepo;
    @GetMapping("/teacherName")
    public String searchTeacher(@RequestBody String teacherName){
       Teacher t = teacherRepo.findByUsername(teacherName).orElseThrow(() ->new  TeacherNotFoundException(teacherName + " name not found"));
        return t.getUsername();
    }

    @PostMapping("/login")
    public String login(@Valid @RequestBody LoginRequest request){
        return authService.login(request.username(),request.password());
    }

    @PostMapping("/register")
    public ResponseEntity<String> register(@Valid @RequestBody RegisterRequest request){
            String response = authService.register(
                    request.username(),
                    request.password(),
                    request.email(),
                    request.address(),
                    request.education(),
                    request.experties(),
                    request.userType());

            return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}
