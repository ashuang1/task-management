package io.github.ashuang1.taskmanagement.repository;

import io.github.ashuang1.taskmanagement.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TaskRepository extends JpaRepository<Task, Long> {

}
