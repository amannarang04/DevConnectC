package com.devconnect.DevConnect.dto.project;

import java.time.LocalDateTime;
import java.util.List;

public record ProjectResponse(
        Long id, String title, String description, List<String> skills,
        Long ownerId, List<Long> memberIds, String githubUrl, LocalDateTime createdAt) { }
