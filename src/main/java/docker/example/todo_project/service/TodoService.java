package docker.example.todo_project.service;

import docker.example.todo_project.database.Todo;
import docker.example.todo_project.repository.TodoRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TodoService {

    private final TodoRepository todoRepository;

    public TodoService(TodoRepository todoRepository) {
        this.todoRepository = todoRepository;
    }

    public List<Todo> getAllTodos(Boolean status, String search) {
        if (status != null) {
            return todoRepository.findByStatus(status);
        }
        if (search != null && !search.isBlank()) {
            return todoRepository.findByTaskContainingIgnoreCase(search);
        }
        return todoRepository.findAll();
    }

    public Todo getTodoById(Long id) {
        return todoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Todo not found with id: " + id));
    }

    public Todo createTodo(Todo todo) {
        todo.setId(null); // Ensure a new row is created on POST
        if (todo.getStatus() == null) {
            todo.setStatus(false);
        }
        return todoRepository.save(todo);
    }

    public Todo updateTodo(Long id, Todo updatedTodo) {
        Todo existing = getTodoById(id);
        existing.setTask(updatedTodo.getTask());
        existing.setDescription(updatedTodo.getDescription());
        if (updatedTodo.getStatus() != null) {
            existing.setStatus(updatedTodo.getStatus());
        }
        return todoRepository.save(existing);
    }

    public void deleteTodo(Long id) {
        Todo existing = getTodoById(id);
        todoRepository.delete(existing);
    }

    public List<Todo> getTodoByStatus(Boolean status) {
        return todoRepository.findByStatus(status);
    }
}
