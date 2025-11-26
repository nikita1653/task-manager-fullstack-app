package com.assignment.backend.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import com.assignment.backend.model.Task;
import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Long> {
    List<Task> findByOwnerId(Long ownerId);
}
