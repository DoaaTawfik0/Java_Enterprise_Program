package com.doaatawfik;


import lombok.Getter;

//@Controller
public class StudentController {

    @Getter
    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }
}
