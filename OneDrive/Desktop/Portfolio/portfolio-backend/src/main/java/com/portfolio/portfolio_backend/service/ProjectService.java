package com.portfolio.portfolio_backend.service;

import com.portfolio.portfolio_backend.model.Projects;
import com.portfolio.portfolio_backend.repository.ProjectRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProjectService {

    private final ProjectRepository projectRepository;

    public ProjectService(ProjectRepository projectRepository) {
        this.projectRepository = projectRepository;
    }

    // Get all projects
    public List<Projects> getAllProjects() {
        return projectRepository.findAll();
    }

    // Get project by ID
    public Optional<Projects> getProjectById(Long id) {
        return projectRepository.findById(id);
    }

    // Create a new project
    public Projects createProject(Projects projects) {
        return projectRepository.save(projects);
    }

    // Update a project
    public Projects updateProject(Long id, Projects projectsDetails) {
        Projects projects = projectRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Project not found"));
        projects.setTitle(projectsDetails.getTitle());
        projects.setDescription(projectsDetails.getDescription());
        projects.setLink(projectsDetails.getLink());
        projects.setImageUrl(projectsDetails.getImageUrl());
        return projectRepository.save(projects);
    }

    // Delete a project
    public void deleteProject(Long id) {
        projectRepository.deleteById(id);
    }
}
