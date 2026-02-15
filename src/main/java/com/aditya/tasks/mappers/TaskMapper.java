package com.aditya.tasks.mappers;

import com.aditya.tasks.domain.dto.TaskDto;
import com.aditya.tasks.domain.entities.Task;

public interface TaskMapper {
    Task fromDto(TaskDto dto);
    TaskDto fromEntity(Task task);
}
