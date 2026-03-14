package com.example.sgtp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.sgtp.Project;

public interface ProjectRepository extends JpaRepository<Project, Long> {
    
}
