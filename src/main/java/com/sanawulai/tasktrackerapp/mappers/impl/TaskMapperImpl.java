package com.sanawulai.tasktrackerapp.mappers.impl;

import com.sanawulai.tasktrackerapp.domain.entities.Task;
import com.sanawulai.tasktrackerapp.domain.entities.dto.TaskDto;
import com.sanawulai.tasktrackerapp.mappers.TaskMapper;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;



@Component
public class TaskMapperImpl implements TaskMapper {
    @Override
    public Task fromDto(TaskDto taskDto) {
        return new Task(
                taskDto.id(),
                taskDto.title(),
                taskDto.description(),
                taskDto.dueDate(),
                taskDto.status(),
                taskDto.priority(),
                null,
                null,
                null
        );
    }

    @Override
    public TaskDto toDto(Task task) {
        return new TaskDto(
                task.getId(),
                task.getTitle(),
                task.getDescription(),
                task.getDueDate(),
                task.getPriority(),
                task.getStatus()
        );
    }
}
