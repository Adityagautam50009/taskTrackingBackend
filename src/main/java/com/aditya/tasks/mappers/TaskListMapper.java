package com.aditya.tasks.mappers;

import com.aditya.tasks.domain.dto.TaskListDto;
import com.aditya.tasks.domain.entities.TaskList;

public interface TaskListMapper {
    TaskList fromDto (TaskListDto dto);
    TaskListDto fromEntity(TaskList dto);
}
