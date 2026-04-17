package com.projects.tasktrackingservice.Service;

import com.projects.tasktrackingservice.Model.Project;
import com.projects.tasktrackingservice.Model.Task;

import java.util.List;

public interface TaskService {

    Task getTaskById(Integer taskId);

    List<Task> getAllTasks();

    Task saveTask(Task task);

    Task updateTask(Task task);
}
