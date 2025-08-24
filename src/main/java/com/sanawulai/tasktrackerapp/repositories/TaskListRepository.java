package com.sanawulai.tasktrackerapp.repositories;

import com.sanawulai.tasktrackerapp.domain.entities.TaskList;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface TaskListRepository extends JpaRepository<TaskList, Long> {
    List<TaskList> id(UUID id);

    Optional<TaskList> findById(UUID id);

    void deleteById(UUID taskListId);
}
