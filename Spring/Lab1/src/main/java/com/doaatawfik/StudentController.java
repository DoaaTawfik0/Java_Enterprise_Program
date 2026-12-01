package com.doaatawfik;


import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;

@Controller
@RequiredArgsConstructor
public class StudentController {

    @Getter
    private final StudentService studentService;
}
