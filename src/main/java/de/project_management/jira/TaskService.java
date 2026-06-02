package de.project_management.jira;

import de.project_management.jira.dto.TaskDTO;
import de.project_management.jira.entity.TaskEntity;
import de.project_management.jira.repository.TaskRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class TaskService {

    private final TaskRepository taskRepository;

    public List<TaskDTO> getAllTasks() {
        return taskRepository.findAll()
                .stream()
                .map(this::mapEntity)
                .toList();
    }

    public TaskDTO getTaskById(Long id) {
        Optional<TaskEntity> taskOptional = taskRepository.findById(id);

        TaskEntity entity = taskOptional.orElseThrow(() ->
                new EntityNotFoundException("Task nicht gefunden")
        );

        return mapEntity(entity);
    }

    public TaskDTO createTask(TaskDTO taskDTO) {
        TaskEntity taskEntity = new TaskEntity();
        taskEntity.setTitle(taskDTO.title());
        taskEntity.setDescription(taskDTO.description());

        return mapEntity(taskRepository.save(taskEntity));
    }

    public void deleteTaskById(Long id) {
        taskRepository.deleteById(id);
    }
    private TaskDTO mapEntity(TaskEntity entity) {
        return new TaskDTO(
                entity.getTitle(),
                entity.getDescription()
        );
    }
}
