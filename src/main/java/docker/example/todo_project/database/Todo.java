package docker.example.todo_project.database;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "TODO")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Todo {

    @Id
    @GeneratedValue (strategy =  GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Task cannot be blank")
    @Column(nullable = false)
    private String task;

    @NotBlank(message = "Description cannot be blank")
    private String description;

    @NotNull(message = "Status must be specified")
    private Boolean status = false;
}
