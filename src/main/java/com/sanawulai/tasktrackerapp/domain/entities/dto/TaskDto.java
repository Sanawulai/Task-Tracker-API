package com.sanawulai.tasktrackerapp.domain.entities.dto;

import com.sanawulai.tasktrackerapp.domain.entities.TaskPriority;
import com.sanawulai.tasktrackerapp.domain.entities.TaskStatus;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

public record TaskDto(

     UUID id,
    String title,
    String description,
    LocalDateTime dueDate,
    TaskPriority priority,
     TaskStatus status

){

}
