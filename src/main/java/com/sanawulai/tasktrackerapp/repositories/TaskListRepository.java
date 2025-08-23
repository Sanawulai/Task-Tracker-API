package com.sanawulai.tasktrackerapp.repositories;

import com.sanawulai.tasktrackerapp.domain.entities.TaskList;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TaskListRepository extends JpaRepository<TaskList, Long> {
}
