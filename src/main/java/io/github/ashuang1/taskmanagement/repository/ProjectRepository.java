package io.github.ashuang1.taskmanagement.repository;

import io.github.ashuang1.taskmanagement.model.Project;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProjectRepository extends JpaRepository<Project, Long> {

}
