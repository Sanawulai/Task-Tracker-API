package com.sanawulai.tasktrackerapp.mappers;

import com.sanawulai.tasktrackerapp.domain.entities.Task;
import com.sanawulai.tasktrackerapp.domain.entities.dto.TaskDto;

public interface TaskMapper {

    Task fromDto(TaskDto taskDto);

    TaskDto toDto(Task task);
}
