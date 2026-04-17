package com.projects.tasktrackingservice.Impl;

import com.projects.tasktrackingservice.Model.Task;
import com.projects.tasktrackingservice.Repository.TaskRepository;
import com.projects.tasktrackingservice.Service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskServiceImpl implements TaskService {

    @Autowired
    private TaskRepository taskRepository;

    @Override
    public Task getTaskById(Integer taskId) {
        return taskRepository.findById(taskId).orElse(new Task());
    }

    @Override
    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

    @Override
    public Task saveTask(Task task) {
        return taskRepository.save(task);
    }

    @Override
    public Task updateTask(Task task) {
        return taskRepository.save(task);
    }
}
