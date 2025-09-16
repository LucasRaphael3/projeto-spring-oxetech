package br.com.springboot.projeto.projeto.controller;

import br.com.springboot.projeto.projeto.dto.TaskDTO;
import br.com.springboot.projeto.projeto.service.TaskService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @PostMapping
    public ResponseEntity<TaskDTO> createTask(Authentication auth, @RequestBody TaskDTO dto) {
        String username = auth.getName();
        return ResponseEntity.ok(taskService.createTask(username, dto));
    }

    @GetMapping
    public ResponseEntity<List<TaskDTO>> listTasks(Authentication auth) {
        String username = auth.getName();
        boolean isAdmin = auth.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));
        return ResponseEntity.ok(taskService.listTasks(username, isAdmin));
    }

    @PutMapping("/{id}")
    public ResponseEntity<TaskDTO> updateTask(Authentication auth, @PathVariable Long id, @RequestBody TaskDTO dto) {
        String username = auth.getName();
        boolean isAdmin = auth.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));
        return ResponseEntity.ok(taskService.updateTask(username, id, dto, isAdmin));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteTask(Authentication auth, @PathVariable Long id) {
        String username = auth.getName();
        boolean isAdmin = auth.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));
        taskService.deleteTask(username, id, isAdmin);
        return ResponseEntity.ok().build();
    }
}
