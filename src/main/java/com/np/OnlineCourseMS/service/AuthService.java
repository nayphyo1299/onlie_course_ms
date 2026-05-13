package com.np.OnlineCourseMS.service;

import com.np.OnlineCourseMS.entities.Education;
import com.np.OnlineCourseMS.entities.Role;
import com.np.OnlineCourseMS.entities.Student;
import com.np.OnlineCourseMS.entities.Teacher;
import com.np.OnlineCourseMS.repos.RoleRepo;
import com.np.OnlineCourseMS.repos.StudentRepo;
import com.np.OnlineCourseMS.repos.TeacherRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Objects;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final StudentRepo studentRepo;
    private final TeacherRepo teacherRepo;
    private final RoleRepo roleRepo;
    private final AuthenticationManager authenticationManager;
    private final PasswordEncoder passwordEncoder;


    public String login(String username,String password){
        var authToken = new UsernamePasswordAuthenticationToken(username,password);
        Authentication authentication = authenticationManager.authenticate(authToken);
        SecurityContextHolder.getContext().setAuthentication(authentication);

        StringBuilder sb = new StringBuilder();
        for (GrantedAuthority role: authentication.getAuthorities()){
            if(role.getAuthority().startsWith("ROLE_")){
                sb.append(role.getAuthority());
            }
        }
        return username +" and "+password+ " is Login Successfully.";
    }

    public String register(
            String username,
            String password,
            String email,
            String address,
            String education,
            List<String> experties,
            String userType
            ){
        String response = switch (userType){

            case"student" -> {
                var studentRole = roleRepo.findByRoleName("ROLE_STUDENT").orElse(null);
                if(Objects.nonNull(studentRole)){
                    var st = createStudent(username,password,email,address,education);
                    st.addRole(studentRole);
                    studentRepo.save(st);
                }else {
                    Role stRole = new Role();
                    stRole.setRoleName("ROLE_STUDENT");
                    roleRepo.save(stRole);
                    var st = createStudent(username,password,email,address,education);
                    st.addRole(stRole);
                    studentRepo.save(st);
                }
                yield "Student Registered Successfully.";
            }
            case"teacher"  ->{
                var teacherRole = roleRepo.findByRoleName("ROLE_TEACHER").orElse(null);
                if(Objects.nonNull(teacherRole)){
                    var tr = createTeacher(username,password,email,BigDecimal.valueOf(0),education);
                    tr.setExperties(experties);
                    tr.addRole(teacherRole);
                    teacherRepo.save(tr);
                }else {
                    Role trRole = new Role();
                    trRole.setRoleName("ROLE_TEACHER");
                    roleRepo.save(trRole);
                    var tr = createTeacher(username,password,email,BigDecimal.valueOf(0),education);
                    tr.setExperties(experties);
                    tr.addRole(trRole);
                    teacherRepo.save(tr);
                }
                yield "Teacher Registered Successfully.";
            }
            default -> "Invalid User Type.";
        };
        return response;
    }

    public Student createStudent(String username,String password,String email,String address,String education){
        Student st = new Student();
        st.setUsername(username);
        st.setPassword(passwordEncoder.encode(password));
        st.setEmail(email);
        st.setAddress(address);
        st.setEducation(Education.valueOf(education));

        return st;
    }

    public Teacher createTeacher(String username, String password, String email,BigDecimal newWorth, String education){
        Teacher tr = new Teacher();
        tr.setUsername(username);
        tr.setPassword(passwordEncoder.encode(password));
        tr.setEmail(email);
        tr.setNewWorth(newWorth);
        tr.setEducation(education);

        return tr;
    }
}
