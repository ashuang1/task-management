package io.github.ashuang1.taskmanagement.repository;

import io.github.ashuang1.taskmanagement.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {

}
