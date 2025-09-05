package com.hems.springsecDemo.controller;

import com.hems.springsecDemo.model.Student;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
public class StudentController {

    List<Student> students = new ArrayList<>(List.of(
            new Student(1,"Hemanth", "Cloud"),
            new Student(2,"Rajesh", "MERN")
    ));

    @GetMapping("csrf")
    public CsrfToken getCsrf(HttpServletRequest req){
        return (CsrfToken) req.getAttribute("_csrf");

    }

    @GetMapping("Students")
    public List<Student> getStudent(){
        return students;
    }
    @PostMapping("Students")
    public void postStudent(@RequestBody Student student){
        students.add(student);

    }

}
