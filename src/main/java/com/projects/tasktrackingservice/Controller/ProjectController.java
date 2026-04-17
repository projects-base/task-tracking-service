package com.projects.tasktrackingservice.Controller;

import com.projects.tasktrackingservice.Model.Project;
import com.projects.tasktrackingservice.Service.ProjectService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class ProjectController {

    @Autowired
    private ProjectService projectService;

    @GetMapping("/project/{id}")
    public Project getProjectById(@PathVariable Integer projectId) {
        System.out.println(String.format("Rest request to get project for Id - %s", projectId));
        return projectService.getProjectById(projectId);
    }

    @GetMapping("/projects")
    public List<Project> getAllProjects() {
        System.out.println(String.format("Rest request to get all projects"));
        return projectService.getAllProjects();
    }

    @PostMapping("/project/create")
    public Project saveProject(@RequestBody Project project) {
        System.out.println(String.format("Rest request to save project, %s", project.toString()));
        return projectService.saveProject(project);
    }

    @PutMapping("/project/edit/{id}")
    public Project saveProject(@PathVariable Integer projectId, @RequestBody Project project) {
        System.out.println(String.format("Rest request to update project for  %s", projectId));
        return projectService.updateProject(project);
    }

}
