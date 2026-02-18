package com.aditya.tasks.service.impl;

import com.aditya.tasks.domain.entities.TaskList;
import com.aditya.tasks.repository.TaskListRepository;
import com.aditya.tasks.service.TaskListService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TaskListServiceImpl implements TaskListService {

    private final TaskListRepository taskListRepository;

    @Override
    public List<TaskList> listTaskLists() {
        return taskListRepository.findAll();
    }

    @Override
    public TaskList createTaskList(TaskList taskList) {
        if(taskList.getId() != null){
            throw new IllegalArgumentException("Task list already has an ID");
        }
        if(taskList.getTitle() == null || taskList.getTitle().isBlank()){
            throw new IllegalArgumentException("Task list title is required");
        }

        LocalDateTime now = LocalDateTime.now();
        return taskListRepository.save(new TaskList(
                null,
                taskList.getTitle(),
                taskList.getDescription(),
                null,
                now,
                now

        ));
    }

    @Override
    public Optional<TaskList> getTaskList(UUID id) {
        return taskListRepository.findById(id);
    }

    @Transactional
    @Override
    public TaskList updateTaskList(UUID taskListId, TaskList taskList) {
        if(taskList.getId() == null){
            throw new IllegalArgumentException("Task list must have an ID");
        }
        if(!Objects.equals(taskListId, taskList.getId())){
            throw new IllegalArgumentException("Attempting to change task list ID, this not permitted");
        }

        TaskList currentTaskList = taskListRepository.findById(taskListId)
                .orElseThrow( () -> new IllegalArgumentException("Task List NOT FOUND"));

        currentTaskList.setTitle(taskList.getTitle());
        currentTaskList.setDescription(taskList.getDescription());
        currentTaskList.setUpdated(LocalDateTime.now());

        return taskListRepository.save(currentTaskList);
    }

    @Override
    public void deleteTaskList(UUID id) {
        taskListRepository.deleteById(id);
    }


}
