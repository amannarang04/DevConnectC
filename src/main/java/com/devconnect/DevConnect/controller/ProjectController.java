package com.devconnect.DevConnect.controller;

import com.devconnect.DevConnect.dto.project.*;
import com.devconnect.DevConnect.service.ProjectService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/projects")
public class ProjectController {
    private final ProjectService service;
    public ProjectController(ProjectService service) { this.service = service; }
    @GetMapping public ResponseEntity<List<ProjectResponse>> getAll() { return ResponseEntity.ok(service.getAllProjects()); }
    @GetMapping("/search") public ResponseEntity<List<ProjectResponse>> search(@RequestParam String skill) { return ResponseEntity.ok(service.getProjectBySkill(skill)); }
    @GetMapping("/developer/{developerId}") public ResponseEntity<List<ProjectResponse>> byDeveloper(@PathVariable Long developerId) { return ResponseEntity.ok(service.getProjectByDeveloperId(developerId)); }
    @GetMapping("/{id}") public ResponseEntity<ProjectResponse> getById(@PathVariable Long id) { return service.getProjectById(id).map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build()); }
    @PostMapping public ResponseEntity<ProjectResponse> create(@Valid @RequestBody CreateProjectRequest request) { return ResponseEntity.status(HttpStatus.CREATED).body(service.createProject(request)); }
    @PutMapping("/{id}") public ResponseEntity<ProjectResponse> replace(@PathVariable Long id, @Valid @RequestBody UpdateProjectRequest request) { return service.replaceProject(id, request).map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build()); }
    @PatchMapping("/{id}") public ResponseEntity<ProjectResponse> update(@PathVariable Long id, @Valid @RequestBody UpdateProjectRequest request) { return service.updateProject(id, request).map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build()); }
}
