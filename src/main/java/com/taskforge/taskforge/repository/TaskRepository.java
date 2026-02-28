package com.taskforge.taskforge.repository;

import com.taskforge.taskforge.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TaskRepository extends JpaRepository<Task, Long> {
}