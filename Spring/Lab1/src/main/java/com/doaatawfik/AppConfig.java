package com.doaatawfik;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;


@Configuration
@ComponentScan("com.doaatawfik")
public class AppConfig {

    @Primary
    @Bean(name = "student_repo")
    public StudentRepo studentRepo() {
        return new StudentRepo();
    }

    @Bean(name = "student_service")
    public StudentService studentService(StudentRepo studentRepo) {
        return new StudentService(studentRepo);
    }

}

