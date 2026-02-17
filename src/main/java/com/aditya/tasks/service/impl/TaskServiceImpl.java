package com.aditya.tasks.service.impl;

import com.aditya.tasks.domain.entities.Task;
import com.aditya.tasks.domain.entities.TaskList;
import com.aditya.tasks.domain.entities.TaskPriority;
import com.aditya.tasks.domain.entities.TaskStatus;
import com.aditya.tasks.repository.TaskListRepository;
import com.aditya.tasks.repository.TaskRepository;
import com.aditya.tasks.service.TaskService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TaskServiceImpl implements TaskService {

    private final TaskRepository taskRepository;
    private final TaskListRepository taskListRepository;

    @Override
    public List<Task> listTasks(UUID taskListId) {
        return taskRepository.findByTaskListId(taskListId);
    }

    @Override
    public Task createTask(UUID taskListId, Task task) {
        if(task.getId()!=null){
            throw new IllegalArgumentException("Task ID is already exists!");
        }
        if(task.getTitle() == null || task.getTitle().isEmpty()){
            throw new IllegalArgumentException("Task Title is empty!");
        }

        TaskPriority taskPriority = Optional.ofNullable(task.getPriority())
                .orElse(TaskPriority.MEDIUM);

        TaskStatus taskStatus = TaskStatus.OPEN;

        TaskList taskList = taskListRepository.findById(taskListId)
                .orElseThrow(() -> new IllegalArgumentException("Task list id not found!"));

        LocalDateTime now = LocalDateTime.now();

        Task taskToSave = new Task(
                null,
                task.getTitle(),
                task.getDescription(),
                task.getDueDate(),
                taskStatus,
                taskPriority,
                taskList,
                now,
                now
        );

        return taskRepository.save(taskToSave);

    }

    @Override
    public Optional<Task> getTask(UUID taskListId, UUID taskId) {
        return taskRepository.findByTaskListIdAndId(taskListId, taskId);
    }
}
