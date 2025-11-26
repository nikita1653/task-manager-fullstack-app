package com.assignment.backend.service;
import com.assignment.backend.model.Task; import com.assignment.backend.model.User; import com.assignment.backend.repo.TaskRepository; import com.assignment.backend.repo.UserRepository; import org.springframework.beans.factory.annotation.Autowired; import org.springframework.stereotype.Service;
import java.util.List; import java.util.Optional;
@Service public class TaskService {
  @Autowired private TaskRepository taskRepository; @Autowired private UserRepository userRepository;
  public Task createTask(String title,String description,Long ownerId){ User owner = userRepository.findById(ownerId).orElseThrow(()->new RuntimeException("Owner not found")); Task t=new Task(title,description,owner); return taskRepository.save(t); }
  public List<Task> getTasksForUser(Long ownerId){ return taskRepository.findByOwnerId(ownerId); }
  public Optional<Task> getById(Long id){ return taskRepository.findById(id); }
  public void delete(Long id){ taskRepository.deleteById(id); }
}
