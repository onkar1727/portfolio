package com.portfolio.portfolio_backend.controller;

import com.portfolio.portfolio_backend.model.Projects;
import com.portfolio.portfolio_backend.service.ProjectService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

//@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/api/projects")
public class ProjectController {

    private final ProjectService projectService;

    public ProjectController(ProjectService projectService) {
        this.projectService = projectService;
    }

    // Get all projects
    @GetMapping
    public List<Projects> getAllProjects() {
        return projectService.getAllProjects();
    }

    // Get a single project by ID
    @GetMapping("/{id}")
    public Projects getProjectById(@PathVariable Long id) {
        return projectService.getProjectById(id)
                .orElseThrow(() -> new RuntimeException("Project not found with id " + id));
    }

    // Create a new project
    @PostMapping
    public Projects createProject(@RequestBody Projects project) {
        return projectService.createProject(project);
    }

    // Update an existing project
    @PutMapping("/{id}")
    public Projects updateProject(@PathVariable Long id, @RequestBody Projects projectDetails) {
        return projectService.updateProject(id, projectDetails);
    }

    // Delete a project
    @DeleteMapping("/{id}")
    public String deleteProject(@PathVariable Long id) {
        projectService.deleteProject(id);
        return "Project with id " + id + " deleted successfully!";
    }
}
