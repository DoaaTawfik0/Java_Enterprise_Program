package com.doaatawfik;

import com.doaatawfik.controller.TaskController;
import com.doaatawfik.repo.TaskRepo;
import com.doaatawfik.service.TaskService;
import com.doaatawfik.utility.TestUtility;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    public static void main() {

        ApplicationContext ctx = new AnnotationConfigApplicationContext("com.doaatawfik");
//
        TaskController controller = ctx.getBean(TaskController.class);
        TaskService service = ctx.getBean(TaskService.class);
        TaskRepo repo = ctx.getBean(TaskRepo.class);
        TestUtility utility = ctx.getBean(TestUtility.class);

        System.out.println("controller bean: " + controller);
//        System.out.println("service: " + controller.getTaskService()); // -------------------------
        System.out.println("service bean: " + service);
        System.out.println("repo bean: " + repo);
        System.out.println("utility bean: " + utility);


    }
}
