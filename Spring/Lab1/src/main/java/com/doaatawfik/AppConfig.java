package com.doaatawfik;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;


@Configuration
public class AppConfig {

    @Bean(name = "student_repo")
    public StudentRepo studentRepo() {
        return new StudentRepo();
    }

    @Bean(name = "student_service")
    public StudentService studentService(StudentRepo studentRepo) {
        return new StudentService(studentRepo);
    }

}

