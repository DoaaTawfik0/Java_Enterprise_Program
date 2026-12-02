package com.doaatawfik;

import lombok.Getter;

//@Service
public class StudentService {
    @Getter
    private final StudentRepo studentRepo;

    public StudentService(StudentRepo studentRepo) {
        this.studentRepo = studentRepo;
    }
}
