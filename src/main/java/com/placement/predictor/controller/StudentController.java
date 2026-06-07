package com.placement.predictor.controller;

import com.placement.predictor.dto.StudentRequest;
import com.placement.predictor.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/student")
public class StudentController {

    @Autowired
    private StudentService studentService;

    @PostMapping("/save")
    public String saveStudent(@RequestBody StudentRequest request) {
        return studentService.saveStudentData(request);
    }

    @GetMapping("/get/{email}")
    public Object getStudent(@PathVariable String email) {
        return studentService.getStudentData(email);
    }
}