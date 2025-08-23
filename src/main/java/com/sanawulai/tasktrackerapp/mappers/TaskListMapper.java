package com.sanawulai.tasktrackerapp.mappers;

import com.sanawulai.tasktrackerapp.domain.entities.TaskList;
import com.sanawulai.tasktrackerapp.domain.entities.dto.TaskListDto;

public interface TaskListMapper {
    TaskList fromDto(TaskListDto taskListDto);

    TaskListDto toDto(TaskList taskList);
}
