package ru.polina.todo.domain;

import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.UUID;

@Data
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Tag {

    @EqualsAndHashCode.Include
    private UUID id;
    private String name;

    public Tag(String name) {
        id = UUID.randomUUID();
        if (name.isBlank() || name.length() > 50) {
            throw new IllegalArgumentException("invalid Tag name");
        }
        this.name = name;
    }

}
