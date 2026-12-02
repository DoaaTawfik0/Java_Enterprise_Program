package com.doaatawfik;


import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import lombok.Getter;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.BeanNameAware;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.stereotype.Controller;

//@Controller
public class StudentController implements BeanNameAware, ApplicationContextAware {

    @Getter
    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @Override
    public void setBeanName(String name) {
        System.out.println("Controller bean: " + name);
    }

    @Override
    public void setApplicationContext(ApplicationContext applicationContext) throws BeansException {
        System.out.println("Controller ApplicationContext: " + applicationContext);
    }

    @PostConstruct
    public void postConstruct() {
        System.out.println("Controller postConstruct");
    }

    @PreDestroy
    public void preDestroy() {
        System.out.println("Controller preDestroy");
    }
}
