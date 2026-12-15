package com.devconnect.DevConnect.dto.project;

import jakarta.validation.constraints.Size;
import java.util.List;

public class UpdateProjectRequest {
    @Size(min = 2) private String projectTitle;
    @Size(min = 2) private String projectDescription;
    private List<String> skills;
    private Long ownerId;
    @Size(max = 255) private String githubUrl;

    public String getProjectTitle() { return projectTitle; }
    public void setProjectTitle(String projectTitle) { this.projectTitle = projectTitle; }
    public String getProjectDescription() { return projectDescription; }
    public void setProjectDescription(String projectDescription) { this.projectDescription = projectDescription; }
    public List<String> getSkills() { return skills; }
    public void setSkills(List<String> skills) { this.skills = skills; }
    public Long getOwnerId() { return ownerId; }
    public void setOwnerId(Long ownerId) { this.ownerId = ownerId; }
    public String getGithubUrl() { return githubUrl; }
    public void setGithubUrl(String githubUrl) { this.githubUrl = githubUrl; }
}
