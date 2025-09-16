package br.com.springboot.projeto.projeto.repository;

import br.com.springboot.projeto.projeto.entity.Task;
import br.com.springboot.projeto.projeto.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Long> {
    List<Task> findByOwner(User owner);
}
