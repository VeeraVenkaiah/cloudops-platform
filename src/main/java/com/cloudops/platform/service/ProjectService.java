package com.cloudops.platform.service;

import com.cloudops.platform.model.Project;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProjectService {

    public List<Project> getAllProjects() {

        return List.of(

            new Project(
                "CloudOps Portfolio Platform",
                "A Java Spring Boot portfolio platform demonstrating DevOps practices, CI/CD automation and cloud deployment.",
                List.of("Java 21", "Spring Boot", "Maven", "Thymeleaf", "Git"),
                "https://github.com/VeeraVenkaiah/cloudops-platform",
                "",
                "In Progress"
            ),

            new Project(
                "AWS Cloud Infrastructure",
                "A practical AWS infrastructure project covering cloud resources, networking and infrastructure automation.",
                List.of("AWS", "EC2", "S3", "IAM", "Terraform"),
                "",
                "",
                "Planned"
            ),

            new Project(
                "CI/CD Automation Pipeline",
                "An automated application build and deployment pipeline using modern DevOps tools.",
                List.of("Jenkins", "Docker", "GitHub", "Maven"),
                "",
                "",
                "Planned"
            )
        );
    }
}
