package com.projects.tasktrackingservice.Controller;

import com.projects.tasktrackingservice.Model.Task;
import com.projects.tasktrackingservice.Service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class TaskController {

    @Autowired
    private TaskService taskService;

    @GetMapping("/task/{id}")
    public Task getTaskById(@PathVariable Integer taskId) {
        System.out.println(String.format("Rest request to get task for Id - %s", taskId));
        return taskService.getTaskById(taskId);
    }

    @GetMapping("/tasks")
    public List<Task> getAlltasks() {
        System.out.println(String.format("Rest request to get all tasks"));
        return taskService.getAllTasks();
    }

    @PostMapping("/task/create")
    public Task savetask(@RequestBody Task task) {
        System.out.println(String.format("Rest request to save task, %s", task.toString()));
        return taskService.saveTask(task);
    }

    @PutMapping("/task/edit/{id}")
    public Task savetask(@PathVariable Integer taskId, @RequestBody Task task) {
        System.out.println(String.format("Rest request to update task for  %s", taskId));
        return taskService.updateTask(task);
    }
}
