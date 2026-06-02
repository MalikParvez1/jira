package de.project_management.jira.dto;

public record UserDTO(
        Long id,
        String firstName,
        String lastName,
        String email
) {
}
