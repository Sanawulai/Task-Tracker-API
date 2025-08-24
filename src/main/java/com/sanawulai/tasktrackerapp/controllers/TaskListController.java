package com.sanawulai.tasktrackerapp.controllers;

import com.sanawulai.tasktrackerapp.domain.entities.TaskList;
import com.sanawulai.tasktrackerapp.domain.entities.dto.TaskListDto;
import com.sanawulai.tasktrackerapp.mappers.TaskListMapper;
import com.sanawulai.tasktrackerapp.services.TaskListService;
import jakarta.transaction.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/task_lists")
public class TaskListController {


    private final TaskListMapper taskListMapper;
    private final TaskListService taskListService;

    public TaskListController(TaskListMapper taskListMapper, TaskListService taskListService) {
        this.taskListMapper = taskListMapper;
        this.taskListService = taskListService;
    }
    @GetMapping
    public List<TaskListDto> listTaskLists() {

      return   taskListService.listTaskLists()
                .stream()
                .map(taskListMapper::toDto)
                .toList();

    }
    @PostMapping
    public TaskListDto createTaskList(@RequestBody TaskListDto taskListDto) {
        TaskList createdTaskList = taskListService.createTaskList(
                taskListMapper.fromDto(taskListDto));
        return taskListMapper.toDto(createdTaskList);
    }

    @GetMapping("/{task_list_id}")
    public Optional<TaskListDto>getTaskList(@PathVariable("task_list_id") UUID taskListId){
        return taskListService.getTaskList(taskListId)
                .map(taskListMapper::toDto);

    }

    @PutMapping("/{task_list_id}")
    public TaskListDto updateTaskList(@PathVariable("task_list_id") UUID taskListId, @RequestBody TaskListDto taskListDto){
        TaskList updatedTaskList = taskListService.updateTaskList(taskListId,taskListMapper.fromDto(taskListDto));
        return taskListMapper.toDto(updatedTaskList);
    }

    @Transactional
    @DeleteMapping("/{task_list_id}")
    public void deleteTaskList(@PathVariable("task_list_id") UUID taskListId){
        taskListService.deleteTaskList(taskListId);
    }


}
