package com.doaatawfik;

import lombok.Getter;
import org.springframework.beans.factory.annotation.Qualifier;

//@Service
public class StudentService {
    @Getter
    private final StudentRepo studentRepo;

    public StudentService(@Qualifier("student_repo") StudentRepo studentRepo) {
        this.studentRepo = studentRepo;
    }
}
