package com.projects.tasktrackingservice.Service;

import com.projects.tasktrackingservice.Model.Project;
import java.util.List;

public interface ProjectService {

    Project getProjectById(Integer projectId);

    List<Project> getAllProjects();

    Project saveProject(Project project);

    Project updateProject(Project project);
}
