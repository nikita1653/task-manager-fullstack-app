package com.assignment.backend.controller;

import com.assignment.backend.dto.TaskRequest;
import com.assignment.backend.model.Task;
import com.assignment.backend.service.TaskService;
import com.assignment.backend.service.UserDetailsHelper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/tasks")
public class TaskController {

  @Autowired
  private TaskService taskService;

  @Autowired
  private UserDetailsHelper userDetailsHelper;

  @GetMapping
  public ResponseEntity<?> list() {
    var maybe = userDetailsHelper.getCurrentUser();
    if (maybe.isEmpty()) {
      return ResponseEntity.status(401).body("unauthorized");
    }
    var user = maybe.get();
    List<Task> tasks = taskService.getTasksForUser(user.getId());
    return ResponseEntity.ok(tasks);
  }

  @PostMapping
  public ResponseEntity<?> create(@Validated @RequestBody TaskRequest req) {
    var maybe = userDetailsHelper.getCurrentUser();
    if (maybe.isEmpty()) {
      return ResponseEntity.status(401).body("unauthorized");
    }
    var user = maybe.get();
    Task t = taskService.createTask(req.getTitle(), req.getDescription(), user.getId());
    return ResponseEntity.status(201).body(t);
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<?> delete(@PathVariable Long id) {
    var maybe = userDetailsHelper.getCurrentUser();
    if (maybe.isEmpty()) {
      return ResponseEntity.status(401).body("unauthorized");
    }
    var user = maybe.get();
    Optional<Task> tOpt = taskService.getById(id);
    if (tOpt.isEmpty()) {
      return ResponseEntity.status(404).body("not found");
    }
    Task t = tOpt.get();
    if (!t.getOwner().getId().equals(user.getId())) {
      return ResponseEntity.status(403).body("forbidden");
    }
    taskService.delete(id);
    return ResponseEntity.ok().body("deleted");
  }
}
