package com.cloudops.platform.model;

import java.util.List;

public class Project {

    private String name;
    private String description;
    private List<String> technologies;
    private String githubUrl;
    private String liveUrl;
    private String status;

    public Project(String name, String description,
                   List<String> technologies,
                   String githubUrl, String liveUrl,
                   String status) {

        this.name = name;
        this.description = description;
        this.technologies = technologies;
        this.githubUrl = githubUrl;
        this.liveUrl = liveUrl;
        this.status = status;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public List<String> getTechnologies() {
        return technologies;
    }

    public String getGithubUrl() {
        return githubUrl;
    }

    public String getLiveUrl() {
        return liveUrl;
    }

    public String getStatus() {
        return status;
    }
}
