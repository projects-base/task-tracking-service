package com.projects.tasktrackingservice.Impl;

import com.projects.tasktrackingservice.Model.Project;
import com.projects.tasktrackingservice.Repository.ProjectRepository;
import com.projects.tasktrackingservice.Service.ProjectService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProjectServiceImpl implements ProjectService {

    @Autowired
    private ProjectRepository projectRepository;

    @Override
    public Project getProjectById(Integer projectId) {
        return projectRepository.findById(projectId).orElse(new Project());
    }

    @Override
    public List<Project> getAllProjects() {
        return projectRepository.findAll();
    }

    @Override
    public Project saveProject(Project project) {
        return projectRepository.save(project);
    }

    @Override
    public Project updateProject(Project project) {
        return projectRepository.save(project);
    }
}
