package de.project_management.jira.dto;

public record TaskDTO(
        Long id,
        String title,
        String description,
        Long assigneeId
) {
}
