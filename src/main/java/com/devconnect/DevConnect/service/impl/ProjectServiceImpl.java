package com.devconnect.DevConnect.service.impl;

import com.devconnect.DevConnect.dto.project.*;
import com.devconnect.DevConnect.model.Developer;
import com.devconnect.DevConnect.model.Project;
import com.devconnect.DevConnect.repository.DeveloperRepository;
import com.devconnect.DevConnect.repository.ProjectRepository;
import com.devconnect.DevConnect.service.ProjectService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class ProjectServiceImpl implements ProjectService {
    private final ProjectRepository repository;
    private final DeveloperRepository developerRepository;
    public ProjectServiceImpl(ProjectRepository repository, DeveloperRepository developerRepository) { this.repository = repository; this.developerRepository = developerRepository; }
    @Override @Transactional(readOnly = true) public List<ProjectResponse> getAllProjects() { return repository.findAll().stream().map(this::toResponse).toList(); }
    @Override @Transactional(readOnly = true) public Optional<ProjectResponse> getProjectById(Long id) { return repository.findById(id).map(this::toResponse); }
    @Override @Transactional(readOnly = true) public List<ProjectResponse> getProjectBySkill(String skill) { return repository.findBySkill(skill).stream().map(this::toResponse).toList(); }
    @Override @Transactional(readOnly = true) public List<ProjectResponse> getProjectByDeveloperId(Long id) { return repository.findByProjectOwner_Id(id).stream().map(this::toResponse).toList(); }
    @Override public ProjectResponse createProject(CreateProjectRequest r) { Developer owner = developerRepository.findById(r.getOwnerId()).orElseThrow(() -> new IllegalArgumentException("Owner developer not found")); Project p = new Project(); p.setProjectTitle(r.getProjectTitle()); p.setProjectDescription(r.getProjectDescription()); p.setSkills(r.getSkills() == null ? List.of() : r.getSkills()); p.setProjectOwner(owner); p.setGitHubUrl(r.getGithubUrl()); return toResponse(repository.save(p)); }
    @Override public Optional<ProjectResponse> replaceProject(Long id, UpdateProjectRequest r) { return repository.findById(id).map(p -> { apply(p, r, true); return toResponse(repository.save(p)); }); }
    @Override public Optional<ProjectResponse> updateProject(Long id, UpdateProjectRequest r) { return repository.findById(id).map(p -> { apply(p, r, false); return toResponse(repository.save(p)); }); }
    private void apply(Project p, UpdateProjectRequest r, boolean replace) { if (replace || r.getProjectTitle()!=null) p.setProjectTitle(r.getProjectTitle()); if (replace || r.getProjectDescription()!=null) p.setProjectDescription(r.getProjectDescription()); if (replace || r.getSkills()!=null) p.setSkills(r.getSkills()==null ? List.of() : r.getSkills()); if (replace || r.getGithubUrl()!=null) p.setGitHubUrl(r.getGithubUrl()); if (r.getOwnerId()!=null) p.setProjectOwner(developerRepository.findById(r.getOwnerId()).orElseThrow(() -> new IllegalArgumentException("Owner developer not found"))); }
    private ProjectResponse toResponse(Project p) { return new ProjectResponse(p.getProjectId(), p.getProjectTitle(), p.getProjectDescription(), p.getSkills(), p.getProjectOwner().getId(), p.getMemberIds(), p.getGitHubUrl(), p.getProjectCreatedAt()); }
}
