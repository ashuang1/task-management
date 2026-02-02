package io.github.ashuang1.taskmanagement.util;

import io.github.ashuang1.taskmanagement.model.Project;
import io.github.ashuang1.taskmanagement.model.Task;
import io.github.ashuang1.taskmanagement.model.User;
import io.github.ashuang1.taskmanagement.repository.ProjectRepository;
import io.github.ashuang1.taskmanagement.repository.TaskRepository;
import io.github.ashuang1.taskmanagement.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataTestRunner implements CommandLineRunner {

  private final UserRepository userRepo;
  private final ProjectRepository projectRepo;
  private final TaskRepository taskRepo;

  public DataTestRunner(
      UserRepository userRepo,
      ProjectRepository projectRepo,
      TaskRepository taskRepo
  ) {
    this.userRepo = userRepo;
    this.projectRepo = projectRepo;
    this.taskRepo = taskRepo;
  }

  @Override
  public void run(String... args) {
    User user = new User("alice", "alice@test.com", "password");
    userRepo.save(user);

    Project project = new Project("Demo Project", "Test project", user);
    projectRepo.save(project);

    Task task = new Task("First task", project);
    taskRepo.save(task);

    System.out.println(taskRepo.findAll());
    taskRepo.delete(task);
  }
}
