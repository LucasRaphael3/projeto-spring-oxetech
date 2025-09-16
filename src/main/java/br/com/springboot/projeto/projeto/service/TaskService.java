package br.com.springboot.projeto.projeto.service;

import br.com.springboot.projeto.projeto.dto.TaskDTO;
import br.com.springboot.projeto.projeto.entity.Task;
import br.com.springboot.projeto.projeto.entity.User;
import br.com.springboot.projeto.projeto.repository.TaskRepository;
import br.com.springboot.projeto.projeto.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TaskService {

    private final TaskRepository taskRepository;
    private final UserRepository userRepository;

    public TaskService(TaskRepository taskRepository, UserRepository userRepository) {
        this.taskRepository = taskRepository;
        this.userRepository = userRepository;
    }

    public TaskDTO createTask(String username, TaskDTO dto) {
        User user = userRepository.findByUsername(username).orElseThrow();
        Task task = Task.builder()
                .title(dto.getTitle())
                .description(dto.getDescription())
                .status(dto.getStatus() == null ? "TODO" : dto.getStatus())
                .owner(user)
                .build();
        task = taskRepository.save(task);
        return toDto(task);
    }

    public List<TaskDTO> listTasks(String username, boolean isAdmin) {
        if (isAdmin) {
            return taskRepository.findAll().stream().map(this::toDto).collect(Collectors.toList());
        } else {
            User user = userRepository.findByUsername(username).orElseThrow();
            return taskRepository.findByOwner(user).stream().map(this::toDto).collect(Collectors.toList());
        }
    }

    public TaskDTO updateTask(String username, Long id, TaskDTO dto, boolean isAdmin) {
        Task task = taskRepository.findById(id).orElseThrow();
        if (!isAdmin && !task.getOwner().getUsername().equals(username)) {
            throw new RuntimeException("Not allowed"); 
        }
        task.setTitle(dto.getTitle());
        task.setDescription(dto.getDescription());
        task.setStatus(dto.getStatus());
        task = taskRepository.save(task);
        return toDto(task);
    }

    public void deleteTask(String username, Long id, boolean isAdmin) {
        Task task = taskRepository.findById(id).orElseThrow();
        if (!isAdmin && !task.getOwner().getUsername().equals(username)) {
            throw new RuntimeException("Not allowed"); 
        }
        taskRepository.delete(task);
    }

    private TaskDTO toDto(Task t) {
        return TaskDTO.builder()
                .id(t.getId())
                .title(t.getTitle())
                .description(t.getDescription())
                .status(t.getStatus())
                .build();
    }
}
