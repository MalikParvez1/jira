package de.project_management.jira;

import de.project_management.jira.dto.TaskDTO;
import de.project_management.jira.entity.TaskEntity;
import de.project_management.jira.entity.UserEntity;
import de.project_management.jira.exception.TaskNotFoundException;
import de.project_management.jira.exception.UserNotFoundException;
import de.project_management.jira.repository.TaskRepository;
import de.project_management.jira.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TaskService {

    private final TaskRepository taskRepository;
    private final UserRepository userRepository;

    public List<TaskDTO> getAllTasks() {
        return taskRepository.findAll()
                .stream()
                .map(this::mapEntity)
                .toList();
    }

    public TaskDTO getTaskById(Long id) {
        return taskRepository.findById(id)
                .map(this::mapEntity)
                .orElseThrow(() -> new TaskNotFoundException(id));
    }

    public TaskDTO createTask(TaskDTO taskDTO) {
        TaskEntity taskEntity = new TaskEntity();
        taskEntity.setTitle(taskDTO.title());
        taskEntity.setDescription(taskDTO.description());

        setAssigneeForTask(taskEntity);

        return mapEntity(taskRepository.save(taskEntity));
    }

    public void deleteTaskById(Long id) {
        taskRepository.deleteById(id);
    }


    private void setAssigneeForTask(TaskEntity taskEntity) {
        if (taskEntity.getAssignee().getId() != null) {
            UserEntity assignee = userRepository.findById(taskEntity.getAssignee().getId())
                    .orElseThrow(() -> new UserNotFoundException(taskEntity.getAssignee().getId()));
            taskEntity.setAssignee(assignee);
        }
    }

    private TaskDTO mapEntity(TaskEntity entity) {
        return new TaskDTO(
                entity.getId(),
                entity.getTitle(),
                entity.getDescription(),
                entity.getAssignee() != null ? entity.getAssignee().getId() : null
        );
    }
}
