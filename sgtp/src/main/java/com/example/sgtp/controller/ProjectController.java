package com.example.sgtp.controller;

import org.springframework.web.bind.annotation.*;
import java.util.List;

import com.example.sgtp.Project;
import com.example.sgtp.repository.ProjectRepository;


@RestController
@RequestMapping("/api/projects")
@CrossOrigin(origins = "http://localhost:5174")
public class ProjectController {
    private final ProjectRepository projectRepository;

    public ProjectController(ProjectRepository projectRepository) {
        this.projectRepository = projectRepository;
    }

    @PostMapping
    public Project createProject(@RequestBody Project project) {
        //TODO: process POST request
        return projectRepository.save(project);
    }
    
    @GetMapping
    public List<Project> getProjects() {
        return projectRepository.findAll();
    }
}
