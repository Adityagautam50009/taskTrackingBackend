package com.aditya.tasks.mappers.impl;

import com.aditya.tasks.domain.dto.TaskDto;
import com.aditya.tasks.domain.entities.Task;
import com.aditya.tasks.mappers.TaskMapper;
import org.springframework.stereotype.Component;


@Component
public class TaskMapperImpl implements TaskMapper {

    @Override
    public Task fromDto(TaskDto dto) {
        return new  Task(
                dto.id(),
                dto.title(),
                dto.description(),
                dto.dueData(),
                dto.status(),
                dto.priority(),
                null,
                null,
                null

        );
    }



    @Override
    public TaskDto fromEntity(Task task) {
        return new TaskDto(
                task.getId(),
                task.getTitle(),
                task.getDescription(),
                task.getDueDate(),
                task.getStatus(),
                task.getPriority()
        );
    }
}
