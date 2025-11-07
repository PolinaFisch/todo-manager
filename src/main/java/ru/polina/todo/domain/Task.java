package ru.polina.todo.domain;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;
import java.util.Set;
import java.util.UUID;

@Data
@AllArgsConstructor
public final class Task {
    private final UUID id;
    private String title;
    private String description;
    private Status status;
    private LocalDate dueDate;
    private Set<Tag> tags;

    private Task() {
        id = UUID.randomUUID();
    }

    public static Task create(String title, String description, LocalDate dueDate, Set<Tag> tags) {
        Task task = new Task();
        task.setTitle(title);
        task.setDescription(description);
        task.setDueDate(dueDate);
        task.setTags(tags);

        return task;
    }

    public Task withStatus(Status status) {
        return new Task(id, title, description, status, dueDate, tags);
    }

    public Task withDescription(String description) {
        return new Task(id, title, description, status, dueDate, tags);
    }

    public Task withTitle(String title) {
        return new Task(id, title, description, status, dueDate, tags);
    }

    private static void validate(String title, String description){
        if (title.isBlank() || title.length() > 200) {
            throw new IllegalArgumentException("title is not valid");
        }
        if(description.length() > 2000){
            throw new IllegalArgumentException("description is not valid");
        }
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;

        Task task = (Task) o;
        return id.equals(task.id);
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }
}
