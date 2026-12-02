package com.doaatawfik;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
    void main() {

        ApplicationContext annotationCTX = new AnnotationConfigApplicationContext(AppConfig.class);

        // 1) Register Beans using Component Scanning
        System.out.println("-------------Component Scanning Test-------------");
        StudentService service1 = annotationCTX.getBean(StudentService.class);
        System.out.println(service1);
        StudentRepo repo1 = annotationCTX.getBean(StudentRepo.class);
        System.out.println(repo1);
        System.out.println(service1.getStudentRepo()); // this should have the same REF as repo bean itself "singleton scope"

//  2) Register Beans using '@Bean' methods [just comment annotations and add bean methods]
        System.out.println("-------------Bean Methods Test-------------");
        StudentService service = annotationCTX.getBean("student_service", StudentService.class);
        StudentRepo repo = annotationCTX.getBean(StudentRepo.class);

        System.out.println(service);
        System.out.println(repo);
        System.out.println(service.getStudentRepo());

//  3) use 'primary to solve issue of 2 qualifying beans'
        System.out.println("-------------Primary test-------------");
        StudentRepo r1 = annotationCTX.getBean(StudentRepo.class);

        System.out.println(r1);

//  4) XML Configuration

        ApplicationContext xmlCTX = new ClassPathXmlApplicationContext("ApplicationConfig.xml");

        System.out.println("-------------XML Configuration test-------------");
        StudentRepo repo2 = xmlCTX.getBean(StudentRepo.class);
        StudentService service2 = xmlCTX.getBean(StudentService.class);

        System.out.println("-------------Singleton depend on prototype-------------");
        System.out.println(service2);
        System.out.println("service repo: " + service2.getStudentRepo());
        System.out.println("service repo: " + service2.getStudentRepo()); // should have same as above because service itself is singleton and has one ref to repo

        System.out.println("repo bean: " + repo2);


    }
}
