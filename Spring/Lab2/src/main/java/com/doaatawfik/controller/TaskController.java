package com.doaatawfik.controller;

import com.doaatawfik.service.TaskService;
import lombok.Getter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

@Controller
//@RequiredArgsConstructor
public class TaskController {
    @Getter

    private TaskService taskService;

    @Autowired
    public TaskController(@Autowired(required = false) TaskService taskService) {
        this.taskService = taskService;
    }

    //    @Autowired
    public TaskController(String text, TaskService taskService) {
        this.taskService = new TaskService();
        System.out.println("controller 2: " + taskService);
    }
}
