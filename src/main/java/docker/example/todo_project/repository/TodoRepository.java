package docker.example.todo_project.repository;

import docker.example.todo_project.database.Todo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TodoRepository extends JpaRepository<Todo, Long> {
    List<Todo> findByStatus (Boolean status);
    List<Todo> findByTaskContainingIgnoreCase(String task);
}
