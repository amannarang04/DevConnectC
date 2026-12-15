package com.devconnect.DevConnect.controller;

import com.devconnect.DevConnect.dto.developer.*;
import com.devconnect.DevConnect.service.DeveloperService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/developers")
public class DeveloperController {
    private final DeveloperService service;
    public DeveloperController(DeveloperService service) { this.service = service; }
    @GetMapping public ResponseEntity<List<DeveloperResponse>> getAll() { return ResponseEntity.ok(service.getAllDevelopers()); }
    @GetMapping("/search") public ResponseEntity<List<DeveloperResponse>> search(@RequestParam String skill) { return ResponseEntity.ok(service.getDeveloperBySkill(skill)); }
    @GetMapping("/{id}") public ResponseEntity<DeveloperResponse> getById(@PathVariable Long id) { return service.getDeveloperById(id).map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build()); }
    @PostMapping public ResponseEntity<DeveloperResponse> create(@Valid @RequestBody CreateDeveloperRequest request) { return ResponseEntity.status(HttpStatus.CREATED).body(service.createDeveloper(request)); }
    @PutMapping("/{id}") public ResponseEntity<DeveloperResponse> replace(@PathVariable Long id, @Valid @RequestBody UpdateDeveloperRequest request) { return service.replaceDeveloper(id, request).map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build()); }
    @PatchMapping("/{id}") public ResponseEntity<DeveloperResponse> update(@PathVariable Long id, @Valid @RequestBody UpdateDeveloperRequest request) { return service.updateDeveloper(id, request).map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build()); }
}
