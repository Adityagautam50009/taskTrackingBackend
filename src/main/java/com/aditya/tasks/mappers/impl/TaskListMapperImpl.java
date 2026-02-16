package com.aditya.tasks.mappers.impl;

import com.aditya.tasks.domain.dto.TaskListDto;
import com.aditya.tasks.domain.entities.Task;
import com.aditya.tasks.domain.entities.TaskList;
import com.aditya.tasks.domain.entities.TaskStatus;
import com.aditya.tasks.mappers.TaskListMapper;
import com.aditya.tasks.mappers.TaskMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class TaskListMapperImpl implements TaskListMapper {

    private final TaskMapper taskMapper;

    @Override
    public TaskList fromDto(TaskListDto dto) {
        return new  TaskList(
                dto.id(),
                dto.title(),
                dto.description(),
                Optional.ofNullable(dto.tasks())
                        .map(tasks -> tasks.stream()
                                .map(taskMapper :: fromDto)
                                .toList()
                        ).orElse(null),
                null,
                null
        );
    }

    @Override
    public TaskListDto toDto(TaskList taskList) {
        return new TaskListDto(
                taskList.getId(),
                taskList.getTitle(),
                taskList.getDescription(),
                Optional.ofNullable(taskList.getTasks())
                        .map(List::size)
                        .orElse(0),
                calculateTaskListProgress(taskList.getTasks()),
                Optional.ofNullable(taskList.getTasks())
                        .map(tasks -> tasks.stream().map(taskMapper :: toDto).toList())
                        .orElse(null)


        );
    }

    private Double calculateTaskListProgress(List<Task> taskLists) {
        if(null==taskLists) return null;

        long closedTaskCount = taskLists.stream()
                .filter(task -> TaskStatus.CLOSED == task.getStatus())
                .count();
        return (double) closedTaskCount/taskLists.size();
    }
}
