package com.doaatawfik.controller;

import com.doaatawfik.service.TaskService;
import lombok.Getter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

@Controller
//@RequiredArgsConstructor
public class TaskController {
    @Getter
    private final TaskService taskService;

//    @Autowired
    public TaskController(TaskService taskService) {
        this.taskService = taskService;
        System.out.println("controller 1: " + taskService);
    }

    public TaskController() {
        this.taskService = new TaskService();
        System.out.println("controller 2: " + taskService);
    }
}
