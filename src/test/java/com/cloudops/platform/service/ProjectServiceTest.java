
package com.cloudops.platform.service;

import com.cloudops.platform.model.Project;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ProjectServiceTest {

    private final ProjectService projectService = new ProjectService();

    @Test
    void shouldReturnAllProjects() {

        List<Project> projects = projectService.getAllProjects();

        assertNotNull(projects);
        assertEquals(3, projects.size());
    }

    @Test
    void shouldReturnCloudOpsPortfolioProject() {

        List<Project> projects = projectService.getAllProjects();

        Project project = projects.get(0);

        assertEquals("CloudOps Portfolio Platform", project.getName());
        assertEquals("In Progress", project.getStatus());
        assertTrue(project.getTechnologies().contains("Java 21"));
    }
}

