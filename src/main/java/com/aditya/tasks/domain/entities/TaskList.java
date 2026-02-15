package com.aditya.tasks.domain.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Data
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(name="task_lists")
public class TaskList {
    @Id
    @GeneratedValue(strategy= GenerationType.UUID)
    @Column(name="id", updatable = false, nullable = false)
    private UUID id;

    @Column(name="title",nullable = false)
    private String title;

    @Column(name="description")
    private String description;


//    CascadeType.Remove means if we delete any TaskList the Tasks will be deleted too
//    CascadeType.Persist means if we save a TaskList the Tasks will be saved too
    @OneToMany(mappedBy = "task_list", cascade = {CascadeType.PERSIST, CascadeType.REMOVE})
    private List<Task> tasks;

    @Column(name="created", nullable = false)
    private LocalDateTime created;

    @Column(name="updated", nullable = false)
    private LocalDateTime updated;


}
